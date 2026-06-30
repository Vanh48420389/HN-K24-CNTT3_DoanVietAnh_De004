package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.strategy.discount;

import org.springframework.stereotype.Component;

@Component("EARLYBIRD")
public class EarlyBirdDiscount implements DiscountStrategy {

    @Override
    public double calculateFinalPrice(double originalPrice) {
        return originalPrice * 0.7; // Giảm 30%
    }
}