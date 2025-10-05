package com.kata.anassallabou.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UderDto(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String city,
        @NotBlank String address
) {}
