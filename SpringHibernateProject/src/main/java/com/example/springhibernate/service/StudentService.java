package com.example.springhibernate.service;

import com.example.springhibernate.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void saveStudent(Student student) {
        em.persist(student);
    }

    public Student getStudent(int id) {
        return em.find(Student.class, id);
    }

    public List<Student> getAllStudents() {
        return em.createQuery("from Student", Student.class).getResultList();
    }

    @Transactional
    public void updateStudent(Student student) {
        em.merge(student);
    }

    @Transactional
    public void deleteStudent(int id) {
        Student student = em.find(Student.class, id);
        if (student != null) {
            em.remove(student);
        }
    }
}
