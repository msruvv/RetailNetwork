package com.example.J_Lab6_2.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Value;

@Value
public class ContactDtoRequest {
    @Email(message = "Email должен быть валидным")
    String email;

    String phone;

    @NotBlank(message = "Адрес не может быть пустым")
    String address;
}

