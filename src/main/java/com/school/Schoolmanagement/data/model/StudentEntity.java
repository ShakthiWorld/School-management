package com.school.Schoolmanagement.data.model;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "STUDENT")
public class StudentEntity {

    @Column(name = "STUD_SID")
    @Id
    private Long studId;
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

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "STUD_SUBJ",joinColumns = {@JoinColumn (name="STUD_SID")},
    inverseJoinColumns = {@JoinColumn(name = "SUBJ_SID")})
    private Set<SubjectEntity> subjects = new HashSet<>();

    @Override
    public String toString() {
        return "name = " + this.getName()+", id = ";
    }
}
