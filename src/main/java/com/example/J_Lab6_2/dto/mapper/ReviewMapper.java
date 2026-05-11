package com.example.J_Lab6_2.dto.mapper;

import com.example.J_Lab6_2.dto.ReviewDtoRequest;
import com.example.J_Lab6_2.dto.ReviewDtoResponse;
import com.example.J_Lab6_2.model.Review;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING)
public interface ReviewMapper {

    Review toEntity(ReviewDtoRequest reviewDtoRequest);

    @Mapping(target = "storeId", source = "store.id")
    ReviewDtoResponse toDto(Review review);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Review partialUpdate(ReviewDtoRequest reviewDtoRequest, @MappingTarget Review review);
}
