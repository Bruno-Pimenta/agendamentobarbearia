package dev.brunopimenta.agendamentobarbearia.service;

import dev.brunopimenta.agendamentobarbearia.dto.AvailableTimeDto;
import dev.brunopimenta.agendamentobarbearia.dto.NextAvailableDayDto;
import dev.brunopimenta.agendamentobarbearia.dto.ScheduleRequestDto;
import dev.brunopimenta.agendamentobarbearia.dto.ScheduledResponseDto;
import dev.brunopimenta.agendamentobarbearia.mapper.ScheduleMapper;
import dev.brunopimenta.agendamentobarbearia.model.BarbershopActivities;
import dev.brunopimenta.agendamentobarbearia.model.Professional;
import dev.brunopimenta.agendamentobarbearia.model.ScheduledService;
import dev.brunopimenta.agendamentobarbearia.repository.ProfessionalRepository;
import dev.brunopimenta.agendamentobarbearia.repository.ScheduledServiceRepository;
import dev.brunopimenta.agendamentobarbearia.repository.BarbershopActivitiesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    private static final LocalTime OPEN_TIME = LocalTime.of(9, 0);
    private static final LocalTime LAST_START_TIME = LocalTime.of(18, 30);
    private static final Duration SERVICE_DURATION = Duration.ofMinutes(30);
    private static final Set<Integer> VALID_MINUTES = Set.of(0, 30);

    @Autowired
    ProfessionalRepository professionalRepository;
    @Autowired
    BarbershopActivitiesRepository serviceRepository;
    @Autowired
    ScheduledServiceRepository scheduledServiceRepository;

    private final ScheduleMapper scheduleMapper = new ScheduleMapper();

    /* =======================
       AGENDAMENTO
       ======================= */

    @Transactional
    public void schedule(ScheduleRequestDto dto) {

        LocalDateTime start = dto.scheduledAt();

        validateScheduleStart(start);

        Professional professional = professionalRepository.findById(dto.professionalId())
                .orElseThrow(() -> new IllegalArgumentException("Profissional não encontrado"));

        BarbershopActivities service = serviceRepository.findById(dto.serviceId())
                .orElseThrow(() -> new IllegalArgumentException("Serviço não encontrado"));

        validateProfessionalBreak(professional, start);
        validateScheduleConflict(professional.getId(), start);

        ScheduledService scheduledService =
                scheduleMapper.toEntity(dto, professional, service);

        scheduledServiceRepository.save(scheduledService);
    }

    private void validateScheduleStart(LocalDateTime start) {

        if (start.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Não é possível agendar no passado");
        }

        LocalTime time = start.toLocalTime();

        if (time.isBefore(OPEN_TIME) || time.isAfter(LAST_START_TIME)) {
            throw new IllegalArgumentException(
                    "Horário inválido. Atendimento das 09:00 às 18:30."
            );
        }

        if (!VALID_MINUTES.contains(time.getMinute())) {
            throw new IllegalArgumentException(
                    "Agendamentos apenas em intervalos de 30 minutos"
            );
        }
    }

    private void validateProfessionalBreak(
            Professional professional,
            LocalDateTime start
    ) {
        LocalTime time = start.toLocalTime();

        if (time.isAfter(professional.getBreakStart())
                && time.isBefore(professional.getBreakEnd())) {
            throw new IllegalArgumentException(
                    "Horário dentro da pausa do profissional"
            );
        }
    }

    private void validateScheduleConflict(
            Long professionalId,
            LocalDateTime start
    ) {
        if (scheduledServiceRepository.existsByProfessional_IdAndScheduledAt(
                professionalId,
                start
        )) {
            throw new IllegalArgumentException(
                    "Profissional já possui agendamento neste horário"
            );
        }

    }

    /* =======================
       DISPONIBILIDADE
       ======================= */

    public List<AvailableTimeDto> getAvailableTimes(
            Long professionalId,
            LocalDate date
    ) {

        LocalDate today = LocalDate.now();

        if (date.isBefore(today)) {
            throw new IllegalArgumentException("Data inválida");
        }

        Professional professional = professionalRepository.findById(professionalId)
                .orElseThrow(() -> new IllegalArgumentException("Profissional não encontrado"));

        boolean isToday = date.equals(today);
        LocalTime now = LocalTime.now();

        Set<LocalTime> scheduledTimes =
                scheduledServiceRepository
                        .findByProfessional_IdAndScheduledAtBetween(
                                professionalId,
                                date.atTime(OPEN_TIME),
                                date.atTime(LAST_START_TIME).plusMinutes(30)
                        )
                        .stream()
                        .map(s -> s.getScheduledAt().toLocalTime())
                        .collect(Collectors.toSet());

        List<AvailableTimeDto> result = new ArrayList<>();

        LocalTime current = OPEN_TIME;

        while (!current.isAfter(LAST_START_TIME)) {

            // Não permite horários no passado (inclusive o horário atual)
            if (isToday && !current.isAfter(now)) {
                current = current.plus(SERVICE_DURATION);
                continue;
            }

            // Pausa do profissional
            if (isWithinBreak(professional, current)) {
                current = current.plus(SERVICE_DURATION);
                continue;
            }

            // Já existe agendamento nesse horário
            if (scheduledTimes.contains(current)) {
                current = current.plus(SERVICE_DURATION);
                continue;
            }

            result.add(new AvailableTimeDto(current));
            current = current.plus(SERVICE_DURATION);
        }

        return result;
    }


    private boolean isWithinBreak(
            Professional professional,
            LocalTime time
    ) {
        return time.isAfter(professional.getBreakStart())
                && time.isBefore(professional.getBreakEnd());
    }

    /* =======================
       PRÓXIMOS DIAS DISPONÍVEIS
       ======================= */

    public List<NextAvailableDayDto> findNext7AvailableDays(
            Long professionalId
    ) {

        professionalRepository.findById(professionalId)
                .orElseThrow(() -> new IllegalArgumentException("Profissional não encontrado"));

        List<NextAvailableDayDto> result = new ArrayList<>();

        LocalDate date = LocalDate.now();
        Set<LocalDate> holidays = fetchNationalHolidays(date.getYear());

        while (result.size() < 7) {

            if (date.getDayOfWeek() == DayOfWeek.SUNDAY
                    || holidays.contains(date)) {
                date = date.plusDays(1);
                continue;
            }

            List<AvailableTimeDto> available =
                    getAvailableTimes(professionalId, date);

            if (!available.isEmpty()) {
                result.add(new NextAvailableDayDto(date));
            }

            date = date.plusDays(1);
        }

        return result;
    }

    /* =======================
       FERIADOS
       ======================= */

    private Set<LocalDate> fetchNationalHolidays(int year) {

        String url = "https://brasilapi.com.br/api/feriados/v1/" + year;
        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<List<Map<String,Object>>> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<>(){}
                );

        return response.getBody().stream()
                .map(item -> LocalDate.parse((String) item.get("date")))
                .collect(Collectors.toSet());
    }

        /* =======================
       HORÁRIOS DISPONÍVEIS PELO PROFISSIONAL
       ======================= */

    public List<ScheduledResponseDto> getSchedulesByProfessional(
            Long professionalId,
            LocalDate date
    ) {
        validateScheduleDate(date);

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);

        List<ScheduledService> schedules =
                scheduledServiceRepository
                        .findByProfessional_IdAndScheduledAtBetweenOrderByScheduledAtAsc(
                                professionalId,
                                startOfDay,
                                endOfDay
                        );

        List<ScheduledResponseDto> result = new ArrayList<>();

        for (ScheduledService schedule : schedules) {
            result.add(scheduleMapper.toDto(schedule));
        }

        return result;
    }

    private void validateScheduleDate(LocalDate date) {
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "A data deve ser hoje ou futura"
            );
        }
    }


}

