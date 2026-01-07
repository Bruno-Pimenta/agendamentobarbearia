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

    private ScheduleMapper scheduleMapper = new ScheduleMapper();

    @Transactional
    public void schedule(ScheduleRequestDto dto) {

        // 1. Validação imediata do horário solicitado confrontado com o horário do negócio
        validateScheduleStart(dto.scheduledAt());

        // 2. Recupera entidades obrigatórias
        Professional professional = professionalRepository.findById(dto.professionalId())
                .orElseThrow(() -> new IllegalArgumentException("Profissional não encontrado"));

        BarbershopActivities service = serviceRepository.findById(dto.serviceId())
                .orElseThrow(() -> new IllegalArgumentException("Serviço não encontrado"));

        LocalDateTime start = dto.scheduledAt();
        LocalDateTime end = start.plus(SERVICE_DURATION);

        // 3. Regras de negócio
        validateProfessionalBreak(professional, start, end);
        validateScheduleConflict(professional.getId(), start, end);

        // 4. Criação da entidade via Mapper
        ScheduledService scheduledService =
                scheduleMapper.toEntity(dto, professional, service);

        // 5. Persistência
        scheduledServiceRepository.save(scheduledService);
    }

    private void validateScheduleStart(LocalDateTime start) {

        LocalTime time = start.toLocalTime();

        if (time.isBefore(OPEN_TIME) || time.isAfter(LAST_START_TIME)) {
            throw new IllegalArgumentException(
                    "Horário inválido. Agendamentos permitidos entre 09:00 e 18:30."
            );
        }

        if (!VALID_MINUTES.contains(time.getMinute())) {
            throw new IllegalArgumentException(
                    "Horário inválido. Agendamentos devem ocorrer em intervalos de 30 minutos."
            );
        }
    }

    private void validateProfessionalBreak(
            Professional professional,
            LocalDateTime start,
            LocalDateTime end
    ) {
        LocalTime breakStart = professional.getBreakStart();
        LocalTime breakEnd = professional.getBreakEnd();

        LocalTime startTime = start.toLocalTime();
        LocalTime endTime = end.toLocalTime();

        boolean overlapsBreak =
                startTime.isBefore(breakEnd)
                        && endTime.isAfter(breakStart);

        if (overlapsBreak) {
            throw new IllegalArgumentException(
                    "Horário conflita com a pausa do profissional"
            );
        }
    }

    private void validateScheduleConflict(
            Long professionalId,
            LocalDateTime newStart,
            LocalDateTime newEnd
    ) {
        //startOfDay e endOfDay definem o intervalo de 24 horas
        LocalDateTime startOfDay = newStart.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);

        //busca pelos serviços agendados para um profissional no intervalo acima
        List<ScheduledService> schedules =
                scheduledServiceRepository
                        .findByProfessionalIdAndScheduledAtBetween(
                                professionalId,
                                startOfDay,
                                endOfDay
                        );

        boolean hasConflict = schedules.stream().anyMatch(existing -> {
            LocalDateTime existingStart = existing.getScheduledAt();
            LocalDateTime existingEnd = existingStart.plus(SERVICE_DURATION);

            return newStart.isBefore(existingEnd)
                    && newEnd.isAfter(existingStart);
        });

        if (hasConflict) {
            throw new IllegalArgumentException(
                    "Profissional já possui agendamento neste horário"
            );
        }
    }

    public List<AvailableTimeDto> getAvailableTimes(
            Long professionalId,
            LocalDate date
    ) {
        LocalDate today = LocalDate.now();

        //Validação já no inicio para datas no passado
        if (date.isBefore(today)) {
            return List.of();
        }

        Professional professional = professionalRepository.findById(professionalId)
                .orElseThrow(() -> new IllegalArgumentException("Profissional não encontrado"));

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);

        List<ScheduledService> scheduled =
                scheduledServiceRepository
                        .findByProfessionalIdAndScheduledAtBetween(
                                professionalId,
                                startOfDay,
                                endOfDay
                        );

        LocalTime now = LocalTime.now();

        //Dia corrente já não possui mais horários possíveis
        if (date.equals(today) && now.isAfter(LAST_START_TIME)) {
            return List.of();
        }

        List<AvailableTimeDto> availableTimes = new ArrayList<>();

        LocalTime current = OPEN_TIME;

        while (!current.isAfter(LAST_START_TIME)) {

            LocalTime slotEnd = current.plus(SERVICE_DURATION);

            // Verificado Temporal de Passado
            if (date.equals(today) && !current.isAfter(now)) {
                current = current.plus(SERVICE_DURATION);
                continue;
            }

            // Validação de Pausa do Profissional
            if (isWithinProfessionalBreak(professional, current, slotEnd)) {
                current = current.plus(SERVICE_DURATION);
                continue;
            }

            // Validação de Conflito
            if (hasScheduleConflict(scheduled, date, current, slotEnd)) {
                current = current.plus(SERVICE_DURATION);
                continue;
            }

            availableTimes.add(new AvailableTimeDto(current, slotEnd));
            current = current.plus(SERVICE_DURATION);
        }

        return availableTimes;
    }


    private boolean isWithinProfessionalBreak(
            Professional professional,
            LocalTime start,
            LocalTime end
    ) {
        return start.isBefore(professional.getBreakEnd())
                && end.isAfter(professional.getBreakStart());
    }

    private boolean hasScheduleConflict(
            List<ScheduledService> scheduled,
            LocalDate date,
            LocalTime start,
            LocalTime end
    ) {
        LocalDateTime slotStart = LocalDateTime.of(date, start);
        LocalDateTime slotEnd = LocalDateTime.of(date, end);

        return scheduled.stream().anyMatch(existing -> {
            LocalDateTime existingStart = existing.getScheduledAt();
            LocalDateTime existingEnd =
                    existingStart.plus(SERVICE_DURATION);

            return slotStart.isBefore(existingEnd)
                    && slotEnd.isAfter(existingStart);
        });
    }

    public List<ScheduledResponseDto> getSchedulesByProfessional(
            Long professionalId,
            LocalDate date
    ) {
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data deve ser hoje ou futura");
        }

        Professional professional = professionalRepository.findById(professionalId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Profissional não encontrado")
                );

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = startOfDay.plusDays(1);

        List<ScheduledService> schedules =
                scheduledServiceRepository
                        .findByProfessionalIdAndScheduledAtBetweenOrderByScheduledAtAsc(
                                professional.getId(),
                                startOfDay,
                                endOfDay
                        );

        return schedules.stream()
                .map(scheduleMapper::toDto)
                .toList();
    }

    public List<NextAvailableDayDto> findNext7AvailableDays(
            Long professionalId
    ) {
        List<NextAvailableDayDto> result = new ArrayList<>();

        LocalDate date = LocalDate.now();
        int year = date.getYear();
        Set<LocalDate> holidays = fetchNationalHolidays(year);

        int found = 0;

        while (found < 7) {

            // 1. Ignora domingos
            if (date.getDayOfWeek() == DayOfWeek.SUNDAY) {
                date = date.plusDays(1);
                continue;
            }

            // 2. Ignora feriados nacionais
            if (holidays.contains(date)) {
                date = date.plusDays(1);
                continue;
            }

            // 3. Verifica disponibilidade
            List<AvailableTimeDto> available =
                    getAvailableTimes(professionalId, date);

            if (!available.isEmpty()) {
                result.add(new NextAvailableDayDto(date, available));
                found++;
            }

            date = date.plusDays(1);
        }

        return result;
    }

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
                .map(item -> LocalDate.parse((String)item.get("date")))
                .collect(Collectors.toSet());
    }


}

