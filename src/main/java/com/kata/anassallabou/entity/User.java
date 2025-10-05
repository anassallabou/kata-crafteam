package com.kata.anassallabou.entity;

import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;

import java.util.List;


@NoArgsConstructor
@Data
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String name;
    private String email;
    private String city;
    private String address;

    @OneToMany(mappedBy = "user")
    private List<Booking> bookings;


    public User(String name, String email, String city, String address) {
        this.name = name;
        this.email = email;
        this.city = city;
        this.address = address;
    }
}