package com.example.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    StudentRepository repo;

    // save
    public void saveStudent(Student s) {

        repo.save(s);
    }

    // get all
    public List<Student> getAllStudents() {

        return repo.findAll();
    }

    // delete
    public void deleteStudent(int id) {

        repo.deleteById(id);
    }

    // get by id
    public Student getStudent(int id) {

        return repo.findById(id).orElse(null);
    }
}