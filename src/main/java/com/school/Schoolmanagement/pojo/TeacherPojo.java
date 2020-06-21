package com.school.Schoolmanagement.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class TeacherPojo {

    private String teachId;
    private String name;
    private String gender;
    private String bloodGrp;
    private String fatherName;
    private String motherName;
    private String qualification;
    private String experience;
    private String contactNo;
    private String emailId;
    private Date doB;
    private Date doJ;
    private String status;
}
