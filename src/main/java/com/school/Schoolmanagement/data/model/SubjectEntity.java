package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "SUBJECT")
public class SubjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "SUBJ_SID")
    private Long subjectId;

    @Column(name = "SUBJ_NAME")
    @NotNull
    private String subjectName;

    @ManyToMany(mappedBy = "subjects")
    private Set<StudentEntity> students = new HashSet<>();

    public Long getSubjectId() { return subjectId; }

    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }

    public String getSubjectName() { return subjectName; }

    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

}
