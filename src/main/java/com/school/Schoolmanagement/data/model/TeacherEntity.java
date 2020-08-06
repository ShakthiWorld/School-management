package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TEACHER")
public class TeacherEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "TEACH_ID")
    private Long teachId;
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

    @OneToOne(fetch = FetchType.LAZY,mappedBy = "classTeachId")
    private ClassEntity classIdAsClassTeacher;

    public Long getTeachId() { return teachId; }

    public void setTeachId(Long teachId) { this.teachId = teachId; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }

    public void setGender(String gender) { this.gender = gender; }

    public String getBloodGrp() { return bloodGrp; }

    public void setBloodGrp(String bloodGrp) { this.bloodGrp = bloodGrp; }

    public String getFatherName() { return fatherName; }

    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getMotherName() { return motherName; }

    public void setMotherName(String motherName) { this.motherName = motherName; }

    public String getQualification() { return qualification; }

    public void setQualification(String qualification) { this.qualification = qualification; }

    public String getExperience() { return experience; }

    public void setExperience(String experience) { this.experience = experience; }

    public String getContactNo() { return contactNo; }

    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getEmailId() { return emailId; }

    public void setEmailId(String emailId) { this.emailId = emailId; }

    public Date getDoB() { return doB; }

    public void setDoB(Date doB) { this.doB = doB; }

    public Date getDoJ() { return doJ; }

    public void setDoJ(Date doJ) { this.doJ = doJ; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public ClassEntity getClassIdAsClassTeacher() { return classIdAsClassTeacher; }

    public void setClassIdAsClassTeacher(ClassEntity classIdAsClassTeacher) { this.classIdAsClassTeacher = classIdAsClassTeacher; }
}
