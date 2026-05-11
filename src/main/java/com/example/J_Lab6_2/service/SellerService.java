package com.example.J_Lab6_2.service;

import com.example.J_Lab6_2.dto.SellerDtoRequest;
import com.example.J_Lab6_2.dto.SellerDtoResponse;
import com.example.J_Lab6_2.dto.mapper.SellerMapper;
import com.example.J_Lab6_2.exception.ResourceNotFoundException;
import com.example.J_Lab6_2.model.Seller;
import com.example.J_Lab6_2.repository.SellerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SellerService {
    private final SellerRepository sellerRepository;
    private final SellerMapper sellerMapper;

    public SellerDtoResponse createSeller(SellerDtoRequest seller) {
        Seller sellerSave = sellerRepository.save(sellerMapper.toEntity(seller));
        return sellerMapper.toDto(sellerSave);
    }

    public SellerDtoResponse findById(Long id) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует продавца с id: " + id));
        return sellerMapper.toDto(seller);
    }

    public List<SellerDtoResponse> findAll() {
        List<Seller> sellers = sellerRepository.findAll();
        return sellers.stream().map(sellerMapper::toDto).toList();
    }

    public SellerDtoResponse updateSeller(Long id, SellerDtoRequest sellerDetails) {
        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует продавца с id: " + id));

        sellerMapper.partialUpdate(sellerDetails, seller);

        return sellerMapper.toDto(sellerRepository.save(seller));
    }

    public void deleteById(Long id) {
        if (!sellerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Не существует продавца с id: " + id);
        }
        sellerRepository.deleteById(id);
    }
}
