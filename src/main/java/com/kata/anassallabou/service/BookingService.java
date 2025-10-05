package com.kata.anassallabou.service;

import com.kata.anassallabou.entity.Booking;
import com.kata.anassallabou.repository.BookingRepository;
import com.kata.anassallabou.repository.TimeSlotRepository;
import com.kata.anassallabou.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final TimeSlotRepository timeSlotRepository;


    public Booking createBooking(Long userId, Long timeSlotId, LocalDate date) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        var timeSlot = timeSlotRepository.findById(timeSlotId)
                .orElseThrow(() -> new RuntimeException("Time slot not found"));

        List<Booking> existingBookings = bookingRepository.findByTimeSlotIdAndDate(timeSlotId, date);
        if (existingBookings.size() >= timeSlot.getCapacity()) {
            throw new RuntimeException("Time slot is full for this date");
        }

        return bookingRepository.save(new Booking(date, user, timeSlot));
    }

    public List<Booking> getBookingsForUser(Long userId) {
        return bookingRepository.findAll()
                .stream()
                .filter(b -> b.getUser().getUserId().equals(userId))
                .toList();
    }
}
