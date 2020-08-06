package com.school.Schoolmanagement.service;

import com.school.Schoolmanagement.data.model.StudentEntity;
import com.school.Schoolmanagement.data.repository.StudentRepository;
import com.school.Schoolmanagement.enums.LoginType;
import com.school.Schoolmanagement.exception.StudentNotFoundException;
import com.school.Schoolmanagement.pojo.LoginRequest;
import com.school.Schoolmanagement.pojo.StudentPojo;
import com.school.Schoolmanagement.pojo.StudentResponse;
import org.modelmapper.Conditions;
import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.*;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CredsService credsService;

    ModelMapper modelMapper = new ModelMapper();

    public StudentResponse getStudentById(String studId) {
        Optional<StudentEntity> studentEntity = studentRepository.findById(studId);
        StudentResponse response = null;
        if(studentEntity.isPresent())
             response = this.convertEntityToResponse(studentEntity);
        else
            throw new StudentNotFoundException();
        return response;
    }

    private StudentResponse convertEntityToResponse(Optional<StudentEntity> studentEntity) {
        StudentEntity studentEntity1=studentEntity.get();

        StudentPojo studentPojo = modelMapper.map(studentEntity1,StudentPojo.class);

        List<StudentPojo> studentPojoList = new ArrayList<>();
        studentPojoList.add(studentPojo);
        StudentResponse response = new StudentResponse(studentPojoList);
        return response;
    }

   //need to automatically generate Ids for students either in DB or in application. - decide on that
    public LoginRequest registerStudent(StudentPojo studentPojo) {
        StudentEntity studentEntity = new StudentEntity();
        modelMapper.getConfiguration().setPropertyCondition(Conditions.isNotNull());
        studentEntity = modelMapper.map(studentPojo,StudentEntity.class);

        studentRepository.save(studentEntity);

        LoginRequest loginRequest = credsService.enterCreds(LoginType.STUDENT,studentEntity.getStudId());

        return loginRequest;
    }

    //working fine
    public void updateExistingStudent(StudentPojo studentPojo,String studId) throws Exception{
        Optional<StudentEntity> studentEntity = studentRepository.findById(studId);
        StudentEntity studentEntity1 = studentEntity.get();
        if(studentEntity1 == null)
            throw new StudentNotFoundException();
        modelMapper.getConfiguration().setFieldMatchingEnabled(true).
                setFieldAccessLevel(Configuration.AccessLevel.PRIVATE).setSkipNullEnabled(true);
        modelMapper.map(studentPojo,studentEntity1);

        studentRepository.save(studentEntity1);
        return;
    }
}
