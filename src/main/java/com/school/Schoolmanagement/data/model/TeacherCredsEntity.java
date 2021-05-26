package com.school.Schoolmanagement.data.model;

import javax.persistence.*;

@Entity
@Table(name = "TEACH_CREDS")
public class TeacherCredsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "TEACH_CREDS_SID")
    private Long teachCredsId;
    @Column(name = "TEACH_USERNAME")
    private String username;
    @Column(name = "TEACH_PWD")
    private String password;
}
