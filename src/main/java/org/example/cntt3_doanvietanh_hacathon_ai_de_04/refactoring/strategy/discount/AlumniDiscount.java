package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.strategy.discount;

import org.springframework.stereotype.Component;

@Component("ALUMNI")
public class AlumniDiscount implements DiscountStrategy {

    @Override
    public double calculateFinalPrice(double originalPrice) {
        return originalPrice - 500000; // Giảm 500k
    }
}