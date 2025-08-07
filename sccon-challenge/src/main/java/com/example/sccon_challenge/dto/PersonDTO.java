package com.example.sccon_challenge.dto;

import java.time.LocalDate;

public record PersonDTO(Long id, String name, LocalDate birthDate, LocalDate admissionDate) {
}
