package com.example.springhibernate.entity;

import jakarta.persistence.*;

@Entity
@Table(name="students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="name")
    private String name;

    @Column(name="email")
    private String email;

    // Constructors, getters, setters
    public Student() {}
    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }
    // getters and setters
}
