package com.example.J_Lab6_2.dto;

import lombok.Value;

@Value
public class ReviewDtoResponse {
    Long id;
    Integer rating;
    String reviewText;
    String author;
    Long storeId;
}
