package com.kata.anassallabou.controller;

import com.kata.anassallabou.dto.DeliveryDto;
import com.kata.anassallabou.entity.Delivery;
import com.kata.anassallabou.enums.DeliveryModes;
import com.kata.anassallabou.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/modes")
@RequiredArgsConstructor
public class DeliveryController {
    private final DeliveryService deliveryService;

    @GetMapping
    public List<Delivery> all() {
        return deliveryService.getAllModes();
    }


    @GetMapping("/types")
    public List<DeliveryModes> types() {
        return Arrays.asList(DeliveryModes.values());
    }

    @PostMapping
    public Delivery create(@RequestBody DeliveryDto body) {
        return deliveryService.createMode(body.modes());
    }
}