package com.kata.anassallabou.service;

import com.kata.anassallabou.entity.TimeSlot;
import com.kata.anassallabou.repository.DeliveryRepository;
import com.kata.anassallabou.repository.TimeSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TimeSlotService {


    private final TimeSlotRepository timeSlotRepository;
    private final DeliveryRepository deliveryRepository;

    public TimeSlot createTimeSlot(Long deliveryModeId, DayOfWeek day, LocalTime start, LocalTime end, int capacity) {
        var deliveryMode = deliveryRepository.findById(deliveryModeId)
                .orElseThrow(() -> new RuntimeException("Delivery mode not found"));
        return timeSlotRepository.save(new TimeSlot(day, start, end, capacity, deliveryMode));
    }

    public List<TimeSlot> getSlotsByModeAndDay(Long deliveryModeId, DayOfWeek day) {
        return timeSlotRepository.findByDeliveryModeIdAndDay(deliveryModeId, day);
    }
}
