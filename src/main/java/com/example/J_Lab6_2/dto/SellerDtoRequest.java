package com.example.J_Lab6_2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.Value;

import java.time.LocalDate;

@Value
public class SellerDtoRequest {
    @NotBlank(message = "Имя не может быть пустым")
    String firstname;

    @NotBlank(message = "Фамилия не может быть пустой")
    String lastname;

    String patronymic;
    String gender;

    @Past(message = "Дата рождения должна быть в прошлом")
    LocalDate birthDate;
}