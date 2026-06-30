package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.event;

import org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.model.Course;
import org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.model.Student;

public class EnrollmentCompletedEvent {
    private final Student student;
    private final Course course;

    public EnrollmentCompletedEvent(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }
}