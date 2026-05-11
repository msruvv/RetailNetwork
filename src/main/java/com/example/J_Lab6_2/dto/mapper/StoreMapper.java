package com.example.J_Lab6_2.dto.mapper;

import com.example.J_Lab6_2.dto.StoreDtoRequest;
import com.example.J_Lab6_2.dto.StoreDtoResponse;
import com.example.J_Lab6_2.model.Review;
import com.example.J_Lab6_2.model.Seller;
import com.example.J_Lab6_2.model.Store;
import org.mapstruct.*;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = MappingConstants.ComponentModel.SPRING)
public interface StoreMapper {
    Store toEntity(StoreDtoRequest storeDtoRequest);

    @Mapping(target = "sellerIds", expression = "java(sellersToSellerIds(store.getSellers()))")
    @Mapping(target = "reviewIds", expression = "java(reviewsToReviewIds(store.getReviews()))")
    StoreDtoResponse toDto(Store store);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Store partialUpdate(StoreDtoRequest storeDtoRequest, @MappingTarget Store store);

    default Set<Long> sellersToSellerIds(Set<Seller> sellers) {
        return sellers.stream().map(Seller::getId).collect(Collectors.toSet());
    }

    default Set<Long> reviewsToReviewIds(Set<Review> reviews) {
        return reviews.stream().map(Review::getId).collect(Collectors.toSet());
    }
}