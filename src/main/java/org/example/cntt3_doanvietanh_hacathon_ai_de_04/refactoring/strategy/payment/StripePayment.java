package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.strategy.payment;

import org.springframework.stereotype.Component;

@Component("STRIPE")
public class StripePayment implements PaymentStrategy {

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing international card via Stripe for: " + amount);
        // Nơi đây sẽ chứa logic gọi API của Stripe thực tế
    }
}