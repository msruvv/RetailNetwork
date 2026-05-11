package com.example.J_Lab6_2.controller;

import com.example.J_Lab6_2.dto.StoreDtoRequest;
import com.example.J_Lab6_2.dto.StoreDtoResponse;
import com.example.J_Lab6_2.service.StoreService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/stores")
public class StoreController {
    private final StoreService storeService;

    @GetMapping
    public ResponseEntity<List<StoreDtoResponse>> getAllStores() {
        return ResponseEntity.ok(storeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreDtoResponse> getStoreById(@PathVariable Long id) {
        return ResponseEntity.ok(storeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<StoreDtoResponse> createStore(@Valid @RequestBody StoreDtoRequest store) {
        return ResponseEntity.status(HttpStatus.CREATED).body(storeService.createStore(store));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StoreDtoResponse> updateStore(@PathVariable Long id,
                                                        @Valid @RequestBody StoreDtoRequest store) {
        return ResponseEntity.ok(storeService.updateStore(id, store));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStore(@PathVariable Long id) {
        storeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{storeId}/sellers/{sellerId}")
    public ResponseEntity<Void> addSellerToStore(@PathVariable Long storeId,
                                                 @PathVariable Long sellerId) {
        storeService.addSellerToStore(storeId, sellerId);
        return ResponseEntity.accepted().build();
    }
}