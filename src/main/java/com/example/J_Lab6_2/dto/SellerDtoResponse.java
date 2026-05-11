package com.example.J_Lab6_2.dto;

import lombok.Value;

import java.time.LocalDate;
import java.util.Set;

@Value
public class SellerDtoResponse {
    Long id;
    String firstname;
    String lastname;
    String patronymic;
    String gender;
    LocalDate birthDate;
    ContactInfoDto contactInfo;
    Set<Long> storeIds;
}

