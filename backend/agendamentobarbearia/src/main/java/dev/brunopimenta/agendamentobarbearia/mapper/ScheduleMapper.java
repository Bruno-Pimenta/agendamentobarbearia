package dev.brunopimenta.agendamentobarbearia.mapper;

import dev.brunopimenta.agendamentobarbearia.dto.ScheduleRequestDto;
import dev.brunopimenta.agendamentobarbearia.dto.ScheduledResponseDto;
import dev.brunopimenta.agendamentobarbearia.model.Professional;
import dev.brunopimenta.agendamentobarbearia.model.ScheduledService;
import dev.brunopimenta.agendamentobarbearia.model.BarbershopActivities;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
public class ScheduleMapper {
    public ScheduledService toEntity(
            ScheduleRequestDto dto,
            Professional professional,
            BarbershopActivities barbershopActivities
    ) {
        ScheduledService scheduledService = new ScheduledService();

        scheduledService.setProfessional(professional);
        scheduledService.setService(barbershopActivities);
        scheduledService.setClientName(dto.clientName());
        scheduledService.setScheduledAt(dto.scheduledAt());
        scheduledService.setWhatsapp(dto.whatsapp());
        scheduledService.setEmail(dto.email());

        return scheduledService;
    }

    public ScheduledResponseDto toDto(ScheduledService entity) {
        return new ScheduledResponseDto(
                entity.getId(),
                entity.getClientName(),
                entity.getScheduledAt(),
                entity.getService().getName(),
                entity.getService().getPrice(),
                entity.getWhatsapp(),
                entity.getEmail()
        );
    }
}
