package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.strategy.discount;

import org.springframework.stereotype.Component;

@Component("NONE")
public class NoDiscount implements DiscountStrategy {

    @Override
    public double calculateFinalPrice(double originalPrice) {
        return originalPrice; // Giữ nguyên giá gốc
    }
}