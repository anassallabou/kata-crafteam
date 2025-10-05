package com.kata.anassallabou.repository;

import com.kata.anassallabou.entity.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.DayOfWeek;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {
    List<TimeSlot> findByDeliveryModeIdAndDay(Long deliveryModeId, DayOfWeek day);
}
