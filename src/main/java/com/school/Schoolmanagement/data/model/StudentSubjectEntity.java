//package com.school.Schoolmanagement.data.model;
//
//import javax.persistence.*;
//import javax.validation.constraints.NotNull;
//import java.util.HashMap;
//import java.util.HashSet;
//import java.util.Map;
//import java.util.Set;
//
//@Entity
//@Table(name = "STUD_SUBJ")
//public class StudentSubjectEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE)
//    @Column(name = "STUD_SUBJ_SID")
//    private Long studSubjId;
//
//    @NotNull
//    @Column(name = "STUD_SID")
//    private Long studId;
//
//    @NotNull
//    @Column(name = "SUBJ_SID")
//    private Long subjId;
//
//    @ManyToMany(cascade = CascadeType.ALL)
//    @JoinTable(name = "MARKS", joinColumns = {@JoinColumn (name = "STUD_SUBJ_ID")},
//    inverseJoinColumns = {@JoinColumn (name = "EXAM_SID")})
//    private Set<ExamEntity> examId = new HashSet<>();
//
//
//}
