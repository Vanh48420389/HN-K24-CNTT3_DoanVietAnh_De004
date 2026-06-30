package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationListener {

    @EventListener
    public void handleEnrollmentCompleted(EnrollmentCompletedEvent event) {
        // Logic gửi SMS thực tế
        System.out.println("Sending SMS notification to student ID: " + event.getStudent().getId()
                + " - Welcome to course: " + event.getCourse().getId());
    }
}