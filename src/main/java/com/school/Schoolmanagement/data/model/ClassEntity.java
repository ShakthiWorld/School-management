package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.Set;

@Entity
@Table(name = "CLASS")
public class ClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "CLASS_ID")
    private Long classId;

    @Column(name = "CLASS_NAME")
    @NotNull
    private String className;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TEACH_ID")
    private TeacherEntity classTeachId;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "CLASS_SUBJ",joinColumns = {@JoinColumn(referencedColumnName = "CLASS_ID")},
    inverseJoinColumns = {@JoinColumn(referencedColumnName = "SUBJ_ID")})
    private Set<SubjectEntity> subjects;

    public Long getClassId() { return classId; }

    public void setClassId(Long classId) { this.classId = classId; }

    public String getClassName() { return className; }

    public void setClassName(String className) { this.className = className; }

    public Set<SubjectEntity> getSubjects() { return subjects; }

    public void setSubjects(Set<SubjectEntity> subjects) { this.subjects = subjects; }

    public TeacherEntity getClassTeachId() { return classTeachId; }

    public void setClassTeachId(TeacherEntity classTeachId) { this.classTeachId = classTeachId; }
}
