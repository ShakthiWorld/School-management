package com.school.Schoolmanagement.data.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "STUDENT_CREDS")
public class StudentCredsEntity {

    public StudentCredsEntity(String studId,String username,String password) {
        this.studId = studId;
        this.username = username;
        this.password = password;
    }
    public StudentCredsEntity() {

    }

    @Id
    @Column(name = "STUD_ID")
    private String studId;
    @Column(name = "USERNAME")
    private String username;
    @Column(name = "PASSWORD")
    private String password;

}
