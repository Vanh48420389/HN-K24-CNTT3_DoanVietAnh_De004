package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.event;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {

    @EventListener
    public void handleEnrollmentCompleted(EnrollmentCompletedEvent event) {
        // Logic gửi email thực tế
        System.out.println("Sending welcome email to student ID: " + event.getStudent().getId()
                + " for course: " + event.getCourse().getId());
    }
}