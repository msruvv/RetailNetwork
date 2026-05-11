package com.example.J_Lab6_2.dto.mapper;

import com.example.J_Lab6_2.dto.ContactInfoDto;
import com.example.J_Lab6_2.dto.SellerDtoRequest;
import com.example.J_Lab6_2.dto.SellerDtoResponse;
import com.example.J_Lab6_2.model.ContactInfo;
import com.example.J_Lab6_2.model.Seller;
import com.example.J_Lab6_2.model.Store;
import org.mapstruct.*;

import java.util.Set;
import java.util.stream.Collectors;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = ContactInfoMapper.class)
public interface SellerMapper {

    Seller toEntity(SellerDtoRequest sellerDtoRequest);

    @Mapping(target = "contactInfo", source = "contactInfo")
    @Mapping(target = "storeIds", expression = "java(storesToStoreIds(seller.getStores()))")
    SellerDtoResponse toDto(Seller seller);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Seller partialUpdate(SellerDtoRequest sellerDtoRequest, @MappingTarget Seller seller);

    default ContactInfoDto contactInfoToContactInfoDto(ContactInfo contactInfo) {
        if (contactInfo == null) {
            return null;
        }
        return new ContactInfoDto(contactInfo.getEmail(), contactInfo.getPhone(), contactInfo.getAddress());
    }

    default Set<Long> storesToStoreIds(Set<Store> stores) {
        return stores.stream().map(Store::getId).collect(Collectors.toSet());
    }
}