package com.school.Schoolmanagement.controller;

import com.school.Schoolmanagement.pojo.LoginRequest;
import com.school.Schoolmanagement.pojo.StudentPojo;
import com.school.Schoolmanagement.pojo.StudentResponse;
import com.school.Schoolmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    public StudentService studentService;

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentDetails(@PathVariable("id") String stud_Id) {
        StudentResponse studentResponse = studentService.getStudentById(stud_Id);
        ResponseEntity<StudentResponse> response = new ResponseEntity<>(studentResponse, HttpStatus.OK);
        return response;
    }

    @PostMapping
    public ResponseEntity<LoginRequest> registerStudent(@RequestBody StudentPojo studentPojo) {
         LoginRequest loginRequest = studentService.registerStudent(studentPojo);
         return new ResponseEntity<>(loginRequest,HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@RequestBody StudentPojo studentPojo,
                                                         @PathVariable("id") String id) throws Exception {
        studentService.updateExistingStudent(studentPojo,id);
        return new ResponseEntity<>(HttpStatus.OK);

    }
}
