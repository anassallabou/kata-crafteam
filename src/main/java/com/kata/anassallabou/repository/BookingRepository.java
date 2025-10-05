package com.kata.anassallabou.repository;

import com.kata.anassallabou.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByTimeSlotIdAndDate(Long timeSlotId, LocalDate date);
}
