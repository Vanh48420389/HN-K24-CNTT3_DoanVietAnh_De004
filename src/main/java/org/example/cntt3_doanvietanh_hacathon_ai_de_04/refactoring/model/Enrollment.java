package org.example.cntt3_doanvietanh_hacathon_ai_de_04.refactoring.model;

public class Enrollment {
    private Student student;
    private Course course;
    private double finalFee;

    public Enrollment(Student student, Course course, double finalFee) {
        this.student = student;
        this.course = course;
        this.finalFee = finalFee;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public double getFinalFee() {
        return finalFee;
    }

    public void setFinalFee(double finalFee) {
        this.finalFee = finalFee;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "student=" + student.getName() +
                ", course=" + course.getName() +
                ", finalFee=" + finalFee +
                '}';
    }
}