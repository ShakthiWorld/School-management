package com.school.Schoolmanagement.model.pojo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "STUDENT")
public class StudentEntity {

    @Column(name = "STUD_ID")
    @Id
    private String id;
    @Column(name = "NAME")
    private String name;
    @Column(name="GENDER")
    private String gender;
    @Column(name="BLOOD_GRP")
    private String bloodGroup;
    @Column(name="DOB")
    private String dob;
    @Column(name="FATHER_NAME")
    private String fatherName;
    @Column(name="MOTHER_NAME")
    private String motherName;
    @Column(name="CLASS")
    private String classInfo;
    @Column(name="CONTACT_NO")
    private String contactNo;

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }

    public void setGender(String gender) { this.gender = gender; }

    public String getBloodGroup() { return bloodGroup; }

    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getDob() { return dob; }

    public void setDob(String dob) { this.dob = dob; }

    public String getFatherName() { return fatherName; }

    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMotherName() { return motherName; }

    public void setMotherName(String motherName) { this.motherName = motherName; }

    public String getClassInfo() { return classInfo; }

    public void setClassInfo(String classInfo) { this.classInfo = classInfo; }

    public String getContactNo() { return contactNo; }

    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
}
