package com.school.Schoolmanagement.data.model;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Entity
@Table(name = "CLASS")
public class ClassEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "CLASS_SID")
    private Long classId;

    @Column(name = "CLASS_NO")
    @NotNull
    private int classNo;

    @Column(name = "CLASS_SEC")
    @NotNull
    private String classSec;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CLASS_TEACH_SID")
    private TeacherEntity classTeachId;

    @OneToMany
    @JoinTable(name = "CLASS_SUBJ_TEACH")
    @MapKeyJoinColumn(name = "SUBJ_SID")
    private Map<SubjectEntity,TeacherEntity> subjTeachMap = new HashMap<>();

    public Long getClassId() { return classId; }

    public void setClassId(Long classId) { this.classId = classId; }

    public TeacherEntity getClassTeachId() { return classTeachId; }

    public void setClassTeachId(TeacherEntity classTeachId) { this.classTeachId = classTeachId; }
}
