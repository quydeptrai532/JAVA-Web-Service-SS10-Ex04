package com.example.ex04.model.dto;
import lombok.Data;

@Data
public class ApplyPromoRequest {
    private Long orderId;
    private String promoCode;
}