package com.kata.anassallabou.controller;

import com.kata.anassallabou.dto.BookingDto;
import com.kata.anassallabou.entity.Booking;
import com.kata.anassallabou.service.BookingService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    public Booking create(@RequestBody BookingDto body) {
        return bookingService.createBooking(body.userId(), body.timeSlotId(), body.date());
    }


    @GetMapping("/by-user/{userId}")
    public List<Booking> forUser(@PathVariable Long userId) {
        return bookingService.getBookingsForUser(userId);
    }
}