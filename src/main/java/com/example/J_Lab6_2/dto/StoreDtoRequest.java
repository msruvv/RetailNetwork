package com.example.J_Lab6_2.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Value;

@Value
public class StoreDtoRequest {
    @NotBlank(message = "Адрес магазина не может быть пустым")
    String address;
}
