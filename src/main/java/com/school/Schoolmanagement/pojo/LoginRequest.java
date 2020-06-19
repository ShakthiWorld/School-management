package com.school.Schoolmanagement.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.school.Schoolmanagement.enums.LoginType;

@JsonIgnoreProperties(value = "true")
public class LoginRequest {

    private LoginType loginType;
    private String id;
    private String username;
    private String password;

}
