package com.example.J_Lab6_2.dto;

import lombok.Value;

import java.util.Set;

@Value
public class StoreDtoResponse {
    Long id;
    String address;
    Set<Long> sellerIds;
    Set<Long> reviewIds;
}