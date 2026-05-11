package com.example.J_Lab6_2.service;

import com.example.J_Lab6_2.dto.ContactDtoRequest;
import com.example.J_Lab6_2.dto.ContactDtoResponse;
import com.example.J_Lab6_2.dto.mapper.ContactInfoMapper;
import com.example.J_Lab6_2.exception.ResourceNotFoundException;
import com.example.J_Lab6_2.model.ContactInfo;
import com.example.J_Lab6_2.model.Seller;
import com.example.J_Lab6_2.repository.ContactInfoRepository;
import com.example.J_Lab6_2.repository.SellerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class ContactInfoService {
    private final ContactInfoRepository contactInfoRepository;
    private final SellerRepository sellerRepository;
    private final ContactInfoMapper contactInfoMapper;

    public ContactDtoResponse getContactInfo(Long sellerId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует продавца с id: " + sellerId));

        ContactInfo contactInfo = seller.getContactInfo();
        if (contactInfo == null) {
            throw new ResourceNotFoundException("У продавца нет контактной информации");
        }

        return contactInfoMapper.toDto(contactInfo);
    }

    public ContactDtoResponse updateContactInfo(Long sellerId, ContactDtoRequest contactDtoRequest) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует продавца с id: " + sellerId));

        ContactInfo contactInfo = seller.getContactInfo();

        if (contactInfo == null) {
            contactInfo = contactInfoMapper.toEntity(contactDtoRequest);
            contactInfo.setSeller(seller);
            contactInfo = contactInfoRepository.save(contactInfo);
            seller.setContactInfo(contactInfo);
        } else {
            contactInfoMapper.partialUpdate(contactDtoRequest, contactInfo);
            contactInfo = contactInfoRepository.save(contactInfo);
        }

        return contactInfoMapper.toDto(contactInfo);
    }
}