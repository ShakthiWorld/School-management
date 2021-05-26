package com.school.Schoolmanagement.data.model;

import com.fasterxml.jackson.databind.annotation.JsonTypeResolver;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "EXAM")
public class ExamEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "EXAM_SID")
    private Long examId;

    @NotNull
    @Column(name = "EXAM_NAME")
    private String examName;

}