package com.example.J_Lab6_2.service;

import com.example.J_Lab6_2.dto.StoreDtoRequest;
import com.example.J_Lab6_2.dto.StoreDtoResponse;
import com.example.J_Lab6_2.dto.mapper.StoreMapper;
import com.example.J_Lab6_2.exception.ResourceNotFoundException;
import com.example.J_Lab6_2.model.Seller;
import com.example.J_Lab6_2.model.Store;
import com.example.J_Lab6_2.repository.SellerRepository;
import com.example.J_Lab6_2.repository.StoreRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class StoreService {
    private final StoreRepository storeRepository;
    private final StoreMapper storeMapper;
    private final SellerRepository sellerRepository;

    public StoreDtoResponse createStore(StoreDtoRequest store) {
        Store storeSave = storeRepository.save(storeMapper.toEntity(store));
        return storeMapper.toDto(storeSave);
    }

    public StoreDtoResponse findById(Long id) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует магазина с id: " + id));
        return storeMapper.toDto(store);
    }

    public List<StoreDtoResponse> findAll() {
        List<Store> stores = storeRepository.findAll();
        return stores.stream().map(storeMapper::toDto).toList();
    }

    public StoreDtoResponse updateStore(Long id, StoreDtoRequest storeDetails) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует магазина с id: " + id));

        storeMapper.partialUpdate(storeDetails, store);

        return storeMapper.toDto(storeRepository.save(store));
    }

    public void deleteById(Long id) {
        if (!storeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Не существует магазина с id: " + id);
        }
        storeRepository.deleteById(id);
    }

    public void addSellerToStore(Long storeId, Long sellerId) {
        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует магазина с id: " + storeId));

        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException("Не существует продавца с id: " + sellerId));

        seller.getStores().add(store);
        sellerRepository.save(seller);
    }
}