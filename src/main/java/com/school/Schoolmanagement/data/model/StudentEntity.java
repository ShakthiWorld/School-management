package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Entity
@Table(name = "STUDENT")
public class StudentEntity {

    @Column(name = "STUD_SID")
    @Id
    private String studId;
    @Column(name = "STUD_NAME")
    @NotNull
    private String name;
    @Column(name = "STUD_USERNAME")
    @NotNull
    private String studUsername;
    @Column(name="GENDER")
    @NotNull
    private String gender;
    @Column(name="BLOOD_GRP")
    @NotNull
    private String bloodGrp;
    @Column(name="CONTACT_NO")
    @NotNull
    private String contactNo;
    @Column(name="EMAIL_ID")
    @NotNull
    private String emailId;
    @Column(name="DOB")
    @Temporal(TemporalType.DATE)
    private Date doB;
    @Column(name="FATHER_NAME")
    private String fatherName;
    @Column(name="MOTHER_NAME")
    private String motherName;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLASS_SID")
    private ClassEntity classId;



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

    public String getStudId() { return studId; }

    public void setStudId(String studId) { this.studId = studId; }

    public String getBloodGrp() { return bloodGrp; }

    public void setBloodGrp(String bloodGrp) { this.bloodGrp = bloodGrp; }

    public Date getDoB() { return doB; }

    public void setDoB(Date doB) { this.doB = doB; }

    @Override
    public String toString() {
        return "name = " + this.getName()+", id = ";
    }
}
