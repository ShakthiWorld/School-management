package com.school.Schoolmanagement.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "TEACHER_CREDS")
public class TeacherCredsEntity {

    @Id
    @Column(name = "TEACH_ID")
    private String teachId;
    @Column(name = "USERNAME")
    private String username;
    @Column(name = "PASSWORD")
    private String password;
}
