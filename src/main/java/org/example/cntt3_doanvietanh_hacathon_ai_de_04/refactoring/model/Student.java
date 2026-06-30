package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String id;
    private String name;
    private List<String> enrolledCourseIds;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.enrolledCourseIds = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Phương thức cấp quyền truy cập khóa học được gọi trong EnrollmentService
    public void addAccess(String courseId) {
        this.enrolledCourseIds.add(courseId);
        System.out.println("Access granted to course: " + courseId + " for student: " + this.name);
    }

    public List<String> getEnrolledCourseIds() {
        return enrolledCourseIds;
    }
}