package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.strategy.payment;

import org.springframework.stereotype.Component;

@Component("BANK_TRANSFER")
public class BankTransferPayment implements PaymentStrategy {

    @Override
    public void processPayment(double amount) {
        System.out.println("Waiting for manual bank transfer confirmation for: " + amount);
        // Nơi đây sẽ chứa logic lưu DB trạng thái chờ duyệt
    }
}