package com.school.Schoolmanagement.data.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "TEACHER")
public class TeacherEntity {

    @Id
    @Column(name = "TEACH_ID")
    private String teachId;
    @Column(name = "NAME")
    private String name;
    @Column(name = "GENDER")
    private String gender;
    @Column(name = "BLOOD_GRP")
    private String bloodGrp;
    @Column(name = "FATHER_NAME")
    private String fatherName;
    @Column(name = "MOTHER_NAME")
    private String motherName;
    @Column(name = "QUALIFICATION")
    private String qualification;
    @Column(name = "EXPERIENCE")
    private String experience;
    @Column(name = "CONTACT_NO")
    private String contactNo;
    @Column(name = "EMAIL_ID")
    private String emailId;
    @Column(name = "DOB")
    private Date doB;
    @Column(name = "DOJ")
    private Date doJ;
    @Column(name = "STATUS")
    private String status;
}
