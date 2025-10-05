package com.kata.anassallabou.service;

import com.kata.anassallabou.entity.Delivery;
import com.kata.anassallabou.enums.DeliveryModes;
import com.kata.anassallabou.repository.DeliveryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public Delivery createMode(DeliveryModes modes) {
        return deliveryRepository.save(new Delivery(modes));
    }

    public List<Delivery> getAllModes() {
        return deliveryRepository.findAll();
    }
}
