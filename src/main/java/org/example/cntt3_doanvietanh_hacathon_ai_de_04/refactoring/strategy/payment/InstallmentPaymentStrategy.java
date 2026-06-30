package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.strategy.payment;

import org.springframework.stereotype.Component;

@Component("INSTALLMENT")
public class InstallmentPaymentStrategy implements PaymentStrategy {

    @Override
    public void processPayment(double amount) {
        // Ví dụ chia làm 3 kỳ thanh toán
        System.out.println("Processing installment payment. First month fee: " + (amount / 3));
        // Logic gọi API của đối tác cung cấp dịch vụ trả góp
    }
}