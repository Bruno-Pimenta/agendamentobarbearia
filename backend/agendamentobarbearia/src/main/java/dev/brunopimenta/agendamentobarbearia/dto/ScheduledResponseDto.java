package dev.brunopimenta.agendamentobarbearia.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ScheduledResponseDto(
        Long id,
        String clientName,
        LocalDateTime scheduledAt,
        String serviceName,
        BigDecimal servicePrice,
        String clientWhatsapp,
        String clientEmail
) {
}
