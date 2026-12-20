package com.example.securityfiltertest.service;

import com.example.securityfiltertest.repository.StudentRepository;
import com.example.securityfiltertest.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    public Student getStudentById(int id){

        Student student = StudentRepository.findByid(id);
    }

}
