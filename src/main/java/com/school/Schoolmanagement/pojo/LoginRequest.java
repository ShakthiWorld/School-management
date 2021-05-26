package com.school.Schoolmanagement.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.school.Schoolmanagement.enums.LoginType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class LoginRequest {

    public LoginRequest(String username,String password) {
        this.username = username;
        this.password = password;
    }
    public LoginRequest() {

    }

    private LoginType loginType;
    private String username;
    private String password;

}
