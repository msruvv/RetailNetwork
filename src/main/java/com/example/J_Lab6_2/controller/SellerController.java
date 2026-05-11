package com.example.J_Lab6_2.controller;

import com.example.J_Lab6_2.dto.ContactDtoRequest;
import com.example.J_Lab6_2.dto.ContactDtoResponse;
import com.example.J_Lab6_2.dto.SellerDtoRequest;
import com.example.J_Lab6_2.dto.SellerDtoResponse;
import com.example.J_Lab6_2.service.ContactInfoService;
import com.example.J_Lab6_2.service.SellerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/sellers")
public class SellerController {
    private final SellerService sellerService;
    private final ContactInfoService contactInfoService;

    @GetMapping
    public ResponseEntity<List<SellerDtoResponse>> getAllSellers() {
        return ResponseEntity.ok(sellerService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SellerDtoResponse> getSellerById(@PathVariable Long id) {
        return ResponseEntity.ok(sellerService.findById(id));
    }

    @PostMapping
    public ResponseEntity<SellerDtoResponse> createSeller(@Valid @RequestBody SellerDtoRequest seller) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sellerService.createSeller(seller));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SellerDtoResponse> updateSeller(@PathVariable Long id,
                                                          @Valid @RequestBody SellerDtoRequest seller) {
        return ResponseEntity.ok(sellerService.updateSeller(id, seller));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeller(@PathVariable Long id) {
        sellerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/contact-info")
    public ResponseEntity<ContactDtoResponse> getContactInfo(@PathVariable Long id) {
        return ResponseEntity.ok(contactInfoService.getContactInfo(id));
    }

    @PutMapping("/{id}/contact-info")
    public ResponseEntity<ContactDtoResponse> updateContactInfo(@PathVariable Long id,
                                                                @Valid @RequestBody ContactDtoRequest contactInfo) {
        return ResponseEntity.ok(contactInfoService.updateContactInfo(id, contactInfo));
    }
}
