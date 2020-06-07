package com.school.Schoolmanagement.service;

import com.school.Schoolmanagement.model.pojo.StudentEntity;
import com.school.Schoolmanagement.model.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;

import javax.transaction.Transactional;

public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public String getStudentById() {
        return "hello";
    }

    @Transactional
    public void registerStudent() {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setId("123");
        studentEntity.setName("abc");
        studentEntity.setGender("MALE");
        studentEntity.setBloodGroup("O+ve");
        studentEntity.setDob("12-09-1998");
        studentEntity.setFatherName("jdhfajh");
        studentEntity.setMotherName("djfhaj");
        studentEntity.setClassInfo("9-B");
        studentEntity.setContactNo("7897517438");

        studentRepository.save(studentEntity);
    }
}
