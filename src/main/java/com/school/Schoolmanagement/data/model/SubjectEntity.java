package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.Set;

@Entity
@Table(name = "SUBJECT")
public class SubjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "SUBJ_ID")
    private Long subjectId;

    @Column(name = "SUBJ_NAME")
    @NotNull
    private String subjectName;

    @ManyToMany(fetch = FetchType.LAZY,mappedBy = "subjects")
    private Set<ClassEntity> classes;

    public Long getSubjectId() { return subjectId; }

    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }

    public String getSubjectName() { return subjectName; }

    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public Set<ClassEntity> getClasses() { return classes; }

    public void setClasses(Set<ClassEntity> classes) { this.classes = classes; }
}
