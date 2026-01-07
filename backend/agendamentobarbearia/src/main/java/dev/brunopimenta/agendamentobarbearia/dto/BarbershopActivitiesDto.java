package dev.brunopimenta.agendamentobarbearia.dto;

import java.math.BigDecimal;

public record BarbershopActivitiesDto(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String serviceImageUrl
) {
}
