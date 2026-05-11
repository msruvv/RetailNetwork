package com.example.J_Lab6_2.service;

import com.example.J_Lab6_2.dto.ReviewDtoRequest;
import com.example.J_Lab6_2.dto.ReviewDtoResponse;
import com.example.J_Lab6_2.dto.mapper.ReviewMapper;
import com.example.J_Lab6_2.exception.ResourceNotFoundException;
import com.example.J_Lab6_2.model.Review;
import com.example.J_Lab6_2.model.Store;
import com.example.J_Lab6_2.repository.ReviewRepository;
import com.example.J_Lab6_2.repository.StoreRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;
    private final StoreRepository storeRepository;

    public ReviewDtoResponse createReview(Long storeId, ReviewDtoRequest review) {
        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует магазина с id: " + storeId));

        Review reviewEntity = reviewMapper.toEntity(review);
        reviewEntity.setStore(store);

        Review savedReview = reviewRepository.save(reviewEntity);
        return reviewMapper.toDto(savedReview);
    }

    public ReviewDtoResponse findById(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует отзыва с id: " + id));
        return reviewMapper.toDto(review);
    }

    public List<ReviewDtoResponse> findAll() {
        List<Review> reviews = reviewRepository.findAll();
        return reviews.stream().map(reviewMapper::toDto).toList();
    }

    public List<ReviewDtoResponse> findByStoreId(Long storeId) {
        List<Review> reviews = reviewRepository.findAll()
                .stream()
                .filter(review -> review.getStore().getId().equals(storeId))
                .toList();
        return reviews.stream().map(reviewMapper::toDto).toList();
    }

    public ReviewDtoResponse updateReview(Long id, ReviewDtoRequest reviewDetails) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует отзыва с id: " + id));

        reviewMapper.partialUpdate(reviewDetails, review);

        return reviewMapper.toDto(reviewRepository.save(review));
    }

    public void deleteById(Long id) {
        if (!reviewRepository.existsById(id)) {
            throw new ResourceNotFoundException("Не существует отзыва с id: " + id);
        }
        reviewRepository.deleteById(id);
    }
}