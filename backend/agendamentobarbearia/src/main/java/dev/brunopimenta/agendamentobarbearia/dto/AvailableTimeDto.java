package dev.brunopimenta.agendamentobarbearia.dto;

import java.time.LocalTime;

public record AvailableTimeDto(
        LocalTime start,
        LocalTime end
) {
}
