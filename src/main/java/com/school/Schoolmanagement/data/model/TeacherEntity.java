package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TEACHER")
public class TeacherEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "TEACH_SID")
    private Long teachId;
    @Column(name = "TEACH_NAME")
    private String name;
    @Column(name = "TEACH_USERNAME")
    private String teachUsername;
    @Column(name = "GENDER")
    private String gender;
    @Column(name = "BLOOD_GRP")
    private String bloodGrp;
    @Column(name = "CONTACT_NO")
    private String contactNo;
    @Column(name = "EMAIL_ID")
    private String emailId;
    @Column(name = "QUALIFICATION")
    private String qualification;
    @Column(name = "EXPERIENCE")
    private String experience;
    @Column(name = "DOB")
    private Date doB;
    @Column(name = "DOJ")
    private Date doJ;

    public Long getTeachId() { return teachId; }

    public void setTeachId(Long teachId) { this.teachId = teachId; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }

    public void setGender(String gender) { this.gender = gender; }

    public String getBloodGrp() { return bloodGrp; }

    public void setBloodGrp(String bloodGrp) { this.bloodGrp = bloodGrp; }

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

    public String getTeachUsername() { return teachUsername; }

    public void setTeachUsername(String teachUsername) { this.teachUsername = teachUsername; }
}
