package com.kata.anassallabou.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.DayOfWeek;

public record TimeSlotDto(
        @NotNull Long deliveryModeId,
        @NotNull DayOfWeek day,
        @NotNull String start,
        @NotNull String end,
        @Min(1) int capacity
) {
}
