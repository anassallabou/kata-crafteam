package com.kata.anassallabou.entity;

import com.kata.anassallabou.enums.DeliveryModes;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@NoArgsConstructor
@Data
public class Delivery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deliveryId;

    @OneToMany(mappedBy = "deliveryMode")
    private List<TimeSlot> timeSlots;

    @Enumerated(EnumType.STRING)
    private DeliveryModes modes;

    public Delivery(DeliveryModes modes) {
        this.modes = modes;
    }
}
