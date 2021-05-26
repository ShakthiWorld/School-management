package com.school.Schoolmanagement.data.model;

import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "STUD_CREDS")
public class StudentCredsEntity {

    public StudentCredsEntity(String username,String password) {
        this.username = username;
        this.password = password;
    }
    public StudentCredsEntity() {

    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "STUD_CREDS_SID")
    private Long studCredsId;
    @Column(name = "STUD_USERNAME")
    private String username;
    @Column(name = "STUD_PWD")
    private String password;

}
