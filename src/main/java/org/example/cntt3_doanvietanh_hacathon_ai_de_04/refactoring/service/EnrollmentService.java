package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.service;

import org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.event.EnrollmentCompletedEvent;
import org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.model.Course;
import org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.model.Enrollment;
import org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.model.Student;
import org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.strategy.discount.DiscountStrategy;
import org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.strategy.payment.PaymentStrategy;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EnrollmentService {

    // Spring tự động thu thập tất cả các class implement DiscountStrategy/PaymentStrategy
    // và gom thành Map với Key là tên Bean (đã định nghĩa ở @Component)
    private final Map<String, DiscountStrategy> discountStrategies;
    private final Map<String, PaymentStrategy> paymentStrategies;
    private final ApplicationEventPublisher eventPublisher;

    public EnrollmentService(Map<String, DiscountStrategy> discountStrategies,
                             Map<String, PaymentStrategy> paymentStrategies,
                             ApplicationEventPublisher eventPublisher) {
        this.discountStrategies = discountStrategies;
        this.paymentStrategies = paymentStrategies;
        this.eventPublisher = eventPublisher;
    }

    public Enrollment enroll(Student student, Course course, String coupon, String paymentType) {

        // 1. Lấy DiscountStrategy (fallback về NONE nếu không có mã hoặc mã sai)
        String discountKey = (coupon != null && discountStrategies.containsKey(coupon)) ? coupon : "NONE";
        DiscountStrategy discountStrategy = discountStrategies.get(discountKey);
        double finalFee = discountStrategy.calculateFinalPrice(course.getPrice());

        // 2. Lấy PaymentStrategy và xử lý
        PaymentStrategy paymentStrategy = paymentStrategies.get(paymentType);
        if (paymentStrategy == null) {
            throw new IllegalArgumentException("Payment method not allowed: " + paymentType);
        }
        paymentStrategy.processPayment(finalFee);

        // 3. Cấp quyền truy cập (Core Business logic)
        student.addAccess(course.getId());

        // 4. Bắn sự kiện (Publish Event) thay vì gọi trực tiếp các hàm gửi thông báo
        eventPublisher.publishEvent(new EnrollmentCompletedEvent(student, course));

        return new Enrollment(student, course, finalFee);
    }
}