package dev.brunopimenta.agendamentobarbearia.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record ScheduleRequestDto(
        @NotNull
        Long professionalId,

        @NotNull
        Long serviceId,

        @NotBlank
        @Size(max = 80)
        String clientName,

        @NotNull
        LocalDateTime scheduledAt,

        @Size(max = 20)
        String whatsapp,

        @Email
        @Size(max = 120)
        String email
) {
}
