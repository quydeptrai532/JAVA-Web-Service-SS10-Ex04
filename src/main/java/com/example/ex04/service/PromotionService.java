package com.example.ex04.service;

import com.example.ex04.exception.BusinessException;
import com.example.ex04.model.dto.ApplyPromoRequest;
import com.example.ex04.model.dto.PromoRequest;
import com.example.ex04.model.entity.Order;
import com.example.ex04.model.entity.Promotion;
import com.example.ex04.repository.OrderRepository;
import com.example.ex04.repository.PromotionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public Promotion createPromotion(PromoRequest request) {
        log.debug("Đang tiến hành tạo mã khuyến mãi: {}", request.getCode());
        Promotion promo = new Promotion();
        promo.setCode(request.getCode());
        promo.setDiscountPercent(request.getDiscountPercent());
        promo.setIsActive(request.getIsActive());
        return promotionRepository.save(promo);
    }

    @Transactional
    public Order applyPromotion(ApplyPromoRequest request) {
        // BẪY DỮ LIỆU 1: Gây lỗi NullPointerException
        if ("CRASH".equals(request.getPromoCode())) {
            throw new NullPointerException("Giả lập lỗi NullPointer đứt kết nối Database!");
        }

        // BẪY DỮ LIỆU 2: Gây lỗi Business (Code hết hạn)
        if ("EXPIRED".equals(request.getPromoCode())) {
            throw new BusinessException("PROMO_EXPIRED", "Mã giảm giá đã hết hạn sử dụng.");
        }

        // Logic thực tế
        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new BusinessException("ORDER_NOT_FOUND", "Không tìm thấy đơn hàng."));

        Promotion promo = promotionRepository.findByCode(request.getPromoCode())
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Mã giảm giá không tồn tại."));

        if (!promo.getIsActive()) {
            throw new BusinessException("PROMO_DISABLED", "Mã giảm giá đang bị vô hiệu hóa.");
        }

        // Tính toán lại giá trị
        double discountAmount = order.getTotalAmount() * (promo.getDiscountPercent() / 100.0);
        double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        return orderRepository.save(order);
    }

    // Hàm phụ trợ tạo Order mẫu
    public Order createDummyOrder(Double amount) {
        Order order = new Order();
        order.setTotalAmount(amount);
        order.setDiscountAmount(0.0);
        order.setFinalAmount(amount);
        return orderRepository.save(order);
    }
}