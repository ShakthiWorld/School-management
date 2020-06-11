package com.school.Schoolmanagement.pojo;

import java.util.Date;

public class StudentPojo {

    private String studId;
    private String name;
    private String gender;
    private String bloodGrp;
    private String fatherName;
    private String motherName;
    private String className;
    private String contactNo;
    private String emailId;
    private Date doB;
    private Date doJ;
    private String status;
    private Date doTc;

    public String getStudId() { return studId; }

    public void setStudId(String studId) { this.studId = studId; }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGrp() {
        return bloodGrp;
    }

    public void setBloodGrp(String bloodGrp) {
        this.bloodGrp = bloodGrp;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public Date getDoB() {
        return doB;
    }

    public void setDoB(Date doB) {
        this.doB = doB;
    }

    public Date getDoJ() {
        return doJ;
    }

    public void setDoJ(Date doJ) {
        this.doJ = doJ;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDoTc() {
        return doTc;
    }

    public void setDoTc(Date doTc) {
        this.doTc = doTc;
    }
}
