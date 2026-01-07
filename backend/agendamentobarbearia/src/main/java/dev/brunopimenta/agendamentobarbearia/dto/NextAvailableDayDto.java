package dev.brunopimenta.agendamentobarbearia.dto;

import java.time.LocalDate;
import java.util.List;

public record NextAvailableDayDto(
        LocalDate date,
        List<AvailableTimeDto> availableSlots
) {
}
