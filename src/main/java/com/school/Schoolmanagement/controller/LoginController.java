package com.school.Schoolmanagement.controller;

import com.school.Schoolmanagement.enums.LoginType;
import com.school.Schoolmanagement.pojo.LoginRequest;
import com.school.Schoolmanagement.service.CredsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @Autowired
    private CredsService credsService;

    @GetMapping(value = "/login/{type}")
    public ResponseEntity<?> login(@PathVariable("type") String type,@RequestBody LoginRequest loginRequest) {
        if(type.equals("student"))
            loginRequest.setLoginType(LoginType.STUDENT);
        else if(type.equals("teacher"))
            loginRequest.setLoginType(LoginType.TEACHER);
        else
            loginRequest.setLoginType(LoginType.ADMIN);
        HttpStatus httpStatus = credsService.loginCheck(loginRequest);
        return new ResponseEntity<>(httpStatus);
    }
}
