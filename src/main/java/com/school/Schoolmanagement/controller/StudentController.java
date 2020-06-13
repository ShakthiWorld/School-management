package com.school.Schoolmanagement.controller;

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
    public String registerStudent() {
        return studentService.registerStudent();
    }

    @PutMapping("/${id}")
    public ResponseEntity<StudentResponse> updateStudent(@RequestBody StudentPojo studentPojo,
                                                         @PathVariable("id") String id) throws Exception {
        StudentResponse studentResponse = studentService.updateExistingStudent(studentPojo,id);
        return new ResponseEntity<>(studentResponse,HttpStatus.CREATED);

    }
}
