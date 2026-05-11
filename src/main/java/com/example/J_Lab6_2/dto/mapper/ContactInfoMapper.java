package com.example.J_Lab6_2.dto.mapper;

import com.example.J_Lab6_2.dto.ContactDtoRequest;
import com.example.J_Lab6_2.dto.ContactDtoResponse;
import com.example.J_Lab6_2.model.ContactInfo;
import org.mapstruct.*;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING)
public interface ContactInfoMapper {

    ContactInfo toEntity(ContactDtoRequest contactDtoRequest);

    ContactDtoResponse toDto(ContactInfo contactInfo);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    ContactInfo partialUpdate(ContactDtoRequest contactDtoRequest, @MappingTarget ContactInfo contactInfo);
}
