package com.example.J_Lab6_2.dto;

import lombok.Value;

@Value
public class ContactDtoResponse {
    String email;
    String phone;
    String address;
}