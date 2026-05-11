package com.example.J_Lab6_2.controller;

import com.example.J_Lab6_2.dto.ReviewDtoRequest;
import com.example.J_Lab6_2.dto.ReviewDtoResponse;
import com.example.J_Lab6_2.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/reviews")
public class ReviewController {
    private final ReviewService reviewService;

    @GetMapping
    public ResponseEntity<List<ReviewDtoResponse>> getAllReviews() {
        return ResponseEntity.ok(reviewService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewDtoResponse> getReviewById(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.findById(id));
    }

    @GetMapping("/store/{storeId}")
    public ResponseEntity<List<ReviewDtoResponse>> getReviewsByStore(@PathVariable Long storeId) {
        return ResponseEntity.ok(reviewService.findByStoreId(storeId));
    }

    @PostMapping("/store/{storeId}")
    public ResponseEntity<ReviewDtoResponse> createReview(@PathVariable Long storeId,
                                                          @Valid @RequestBody ReviewDtoRequest review) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.createReview(storeId, review));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReviewDtoResponse> updateReview(@PathVariable Long id,
                                                          @Valid @RequestBody ReviewDtoRequest review) {
        return ResponseEntity.ok(reviewService.updateReview(id, review));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        reviewService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}