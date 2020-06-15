package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Entity
@Table(name = "STUDENT")
public class StudentEntity {

    @Column(name = "STUD_ID")
    @Id
    @GeneratedValue
    private String studId;
    @Column(name = "NAME")
    @NotNull
    private String name;
    @Column(name="GENDER")
    @NotNull
    private String gender;
    @Column(name="BLOOD_GRP")
    @NotNull
    private String bloodGrp;
    @Column(name="DOB")
    @Temporal(TemporalType.DATE)
    private Date doB;
    @Column(name="FATHER_NAME")
    private String fatherName;
    @Column(name="MOTHER_NAME")
    private String motherName;
    @Column(name="CLASS")
    @NotNull
    private String className;
    @Column(name="CONTACT_NO")
    @NotNull
    private String contactNo;
    @Column(name="EMAIL_ID")
    @NotNull
    private String emailId;
    @Column(name = "DOJ")
    @Temporal(TemporalType.DATE)
    private Date doJ;
    @Column(name = "STATUS")
    @NotNull
    private String status;
    @Column(name = "DOTC")
    @Temporal(TemporalType.DATE)
    private Date doTc;



    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }

    public void setGender(String gender) { this.gender = gender; }

    public String getFatherName() { return fatherName; }

    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMotherName() { return motherName; }

    public void setMotherName(String motherName) { this.motherName = motherName; }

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

    public String getStudId() { return studId; }

    public void setStudId(String studId) { this.studId = studId; }

    public String getBloodGrp() { return bloodGrp; }

    public void setBloodGrp(String bloodGrp) { this.bloodGrp = bloodGrp; }

    public Date getDoB() { return doB; }

    public void setDoB(Date doB) { this.doB = doB; }

    public String getClassName() { return className; }

    public void setClassName(String className) { this.className = className; }

    @Override
    public String toString() {
        return "name = " + this.getName()+", id = ";
    }
}
