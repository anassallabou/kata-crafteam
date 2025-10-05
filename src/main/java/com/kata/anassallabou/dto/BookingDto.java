package com.kata.anassallabou.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record BookingDto(
        @NotNull Long userId,
        @NotNull Long timeSlotId,
        @NotNull LocalDate date
) {
}
