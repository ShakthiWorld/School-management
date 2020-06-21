package com.school.Schoolmanagement.service;

import com.school.Schoolmanagement.data.model.StudentCredsEntity;
import com.school.Schoolmanagement.data.repository.StudentCredsRepository;
import com.school.Schoolmanagement.enums.LoginType;
import com.school.Schoolmanagement.pojo.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CredsService {
    @Autowired
    private StudentCredsRepository studentCredsRepository;

    public HttpStatus loginCheck(LoginRequest loginRequest) {
        if(loginRequest.getLoginType()==null || loginRequest.getId() == null ||
                loginRequest.getPassword() == null || loginRequest.getUsername() == null)
            return HttpStatus.BAD_REQUEST;

        if(loginRequest.getLoginType() == LoginType.STUDENT) {
            List<StudentCredsEntity> studentCredsEntity = studentCredsRepository.findByStudIdUsernamePassword(
                    loginRequest.getId(),loginRequest.getUsername(),loginRequest.getPassword());
            if(studentCredsEntity.size() == 0 || studentCredsEntity == null)
                return HttpStatus.UNAUTHORIZED;
            return HttpStatus.OK;
        }
        return HttpStatus.BAD_REQUEST;
    }

    public LoginRequest enterCreds(LoginType loginType, String id) {
        if(loginType == LoginType.STUDENT) {
            StudentCredsEntity studentCredsEntity = new StudentCredsEntity(id,id,"password");
            studentCredsRepository.save(studentCredsEntity);
        }
        return new LoginRequest(id,id,"password");
    }
}
