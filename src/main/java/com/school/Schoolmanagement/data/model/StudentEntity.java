package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import java.util.Date;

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
    @Temporal(TemporalType.DATE)
    private Date dob;
    @Column(name="FATHER_NAME")
    private String fatherName;
    @Column(name="MOTHER_NAME")
    private String motherName;
    @Column(name="CLASS")
    private String classInfo;
    @Column(name="CONTACT_NO")
    private String contactNo;
    @Column(name="EMAIL_ID")
    private String emailId;
    @Column(name = "DOJ")
    @Temporal(TemporalType.TIMESTAMP)
    private Date doJ;
    @Column(name = "STATUS")
    private String status;
    @Column(name = "DOTC")
    @Temporal(TemporalType.DATE)
    private Date doTc;

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }

    public void setGender(String gender) { this.gender = gender; }

    public String getBloodGroup() { return bloodGroup; }

    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public Date getDob() { return dob; }

    public void setDob(Date dob) { this.dob = dob; }

    public String getFatherName() { return fatherName; }

    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMotherName() { return motherName; }

    public void setMotherName(String motherName) { this.motherName = motherName; }

    public String getClassInfo() { return classInfo; }

    public void setClassInfo(String classInfo) { this.classInfo = classInfo; }

    public String getContactNo() { return contactNo; }

    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getEmailId() { return emailId; }

    public void setEmailId(String emailId) { this.emailId = emailId; }

    public Date getDoJ() { return doJ; }

    public void setDoJ(Date doJ) { this.doJ = doJ; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public Date getDoTc() { return doTc; }

    public void setDoTc(Date doTc) { this.doTc = doTc; }

    @Override
    public String toString() {
        return "name = " + this.getName()+", id = " +this.getId();
    }
}
