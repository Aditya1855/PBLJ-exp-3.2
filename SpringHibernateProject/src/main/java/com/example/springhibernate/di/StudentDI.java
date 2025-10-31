package com.example.springhibernate.entity;

import com.example.springhibernate.model.Course;

public class Student {
    private String name;
    private Course course;

    public Student(Course course) {
        this.course = course;
    }

    public void showCourse() {
        System.out.println("Student enrolled in: " + course.getCourseName());
    }
}
