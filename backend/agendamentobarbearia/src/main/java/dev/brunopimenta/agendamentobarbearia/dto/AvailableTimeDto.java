package dev.brunopimenta.agendamentobarbearia.dto;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public record AvailableTimeDto(String available) {
    public AvailableTimeDto(LocalTime time) {
        this(time.truncatedTo(ChronoUnit.MINUTES).toString());
    }
}

