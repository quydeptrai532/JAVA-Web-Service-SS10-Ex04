package com.example.ex04.controller;

import com.example.ex04.model.dto.ApplyPromoRequest;
import com.example.ex04.model.dto.PromoRequest;
import com.example.ex04.service.PromotionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    // Yêu cầu @Valid để kích hoạt Validation ở DTO
    @PostMapping
    public ResponseEntity<?> createPromotion(@Valid @RequestBody PromoRequest request) {
        return ResponseEntity.ok(promotionService.createPromotion(request));
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyPromotion(@RequestBody ApplyPromoRequest request) {
        return ResponseEntity.ok(promotionService.applyPromotion(request));
    }

    // API phụ trợ tạo Order
    @PostMapping("/orders/dummy")
    public ResponseEntity<?> createDummyOrder(@RequestParam Double amount) {
        return ResponseEntity.ok(promotionService.createDummyOrder(amount));
    }
}