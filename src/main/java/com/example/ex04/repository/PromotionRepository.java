package com.example.ex04.repository;

import com.example.ex04.model.entity.Order;
import com.example.ex04.model.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {
    Optional<Promotion> findByCode(String code);
}

