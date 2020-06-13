package com.school.Schoolmanagement.service;

import com.school.Schoolmanagement.data.model.StudentEntity;
import com.school.Schoolmanagement.data.repository.StudentRepository;
import com.school.Schoolmanagement.pojo.StudentPojo;
import com.school.Schoolmanagement.pojo.StudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    //working fine
    // TODO: Add unit tests as and when we write a particular testable unit
    public StudentResponse getStudentById(String studId) {
        Optional<StudentEntity> studentEntity = studentRepository.findById(studId);
        StudentResponse response = null;
        if(studentEntity.isPresent())
             response = this.convertEntityToResponse(studentEntity);
        return response;
    }

    private StudentResponse convertEntityToResponse(Optional<StudentEntity> studentEntity) {
        StudentEntity studentEntity1=studentEntity.get();
        StudentPojo studentPojo = new StudentPojo();

        // TODO: Can this not be automated?
        studentPojo.setStudId(studentEntity1.getId());
        studentPojo.setName(studentEntity1.getName());
        studentPojo.setBloodGrp(studentEntity1.getBloodGroup());
        studentPojo.setGender(studentEntity1.getGender());
        studentPojo.setFatherName(studentEntity1.getFatherName());
        studentPojo.setMotherName(studentEntity1.getMotherName());
        studentPojo.setClassName(studentEntity1.getClassInfo());
//        studentPojo.setDoB(studentEntity1.getDob());
        studentPojo.setContactNo(studentEntity1.getContactNo());
        studentPojo.setEmailId(studentEntity1.getEmailId());
        studentPojo.setStatus(studentEntity1.getStatus());

        List<StudentPojo> studentPojoList = new ArrayList<>();
        studentPojoList.add(studentPojo);
        // TODO: Do we need array conversion?
        StudentResponse response = new StudentResponse(studentPojoList.toArray(new StudentPojo[studentPojoList.size()]));
        return response;
    }

    //need to pass requestBody as pojo and register... need to automatically generate Ids for students either in DB or in application.
    public String registerStudent() {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setId("123");
        studentEntity.setName("abc");
        studentEntity.setGender("MALE");
        studentEntity.setBloodGroup("O+ve");
//        studentEntity.setDob(Date.from(Instant.parse("1998-08-23")));
        studentEntity.setFatherName("jdhfajh");
        studentEntity.setMotherName("djfhaj");
        studentEntity.setClassInfo("9-B");
        studentEntity.setContactNo("7897517438");
        studentEntity.setEmailId("askdjk@gmail.com");
        studentEntity.setStatus("ACTIVE");

        studentRepository.save(studentEntity);
        return studentEntity.getId();
    }

    //currently method not working - need to check on this...
    public StudentResponse updateExistingStudent(StudentPojo studentPojo,String studId) throws Exception{
        Optional<StudentEntity> studentEntity = studentRepository.findById(studId);
        StudentEntity studentEntity1 = studentEntity.get();
        if(studentEntity1 == null)
            throw new Exception("No student found for existing Id");
        // TODO: What will happen on this Exception?

        studentRepository.delete(studentEntity1);

        if(studentPojo.getName()!=null)
            studentEntity1.setName(studentPojo.getName());
        if(studentPojo.getGender()!=null)
            studentEntity1.setGender(studentPojo.getGender());
        studentRepository.save(studentEntity1);

        List<StudentPojo> studentPojoList = new ArrayList<>();
        studentPojoList.add(studentPojo);
        return new StudentResponse(studentPojoList.toArray(new StudentPojo[studentPojoList.size()]));
    }
}
