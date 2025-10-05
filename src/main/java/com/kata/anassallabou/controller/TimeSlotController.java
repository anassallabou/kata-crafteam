package com.kata.anassallabou.controller;

import com.kata.anassallabou.dto.TimeSlotDto;
import com.kata.anassallabou.entity.TimeSlot;
import com.kata.anassallabou.service.TimeSlotService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/time-slots")
@RequiredArgsConstructor
public class TimeSlotController {
    private final TimeSlotService timeSlotService;


    @PostMapping
    public TimeSlot create(@RequestBody TimeSlotDto body) {
        return timeSlotService.createTimeSlot(
                body.deliveryModeId(),
                body.day(),
                LocalTime.parse(body.start()),   // "HH:mm"
                LocalTime.parse(body.end()),     // "HH:mm"
                body.capacity()
        );
    }

    @GetMapping("/search")
    public List<TimeSlot> byModeAndDay(@RequestParam Long deliveryModeId,
                                       @RequestParam DayOfWeek day) {
        return timeSlotService.getSlotsByModeAndDay(deliveryModeId, day);
    }
}
