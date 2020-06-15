package com.school.Schoolmanagement.pojo;

import com.school.Schoolmanagement.data.model.StudentEntity;

import java.util.List;

public class StudentResponse {

    public StudentResponse(List<StudentPojo> studentPojoList) {
        this.studentPojoList = studentPojoList;
    }
    private List<StudentPojo> studentPojoList;
    public List getStudentPojoList() {
        return studentPojoList;
    }

    public void setStudentPojoList(List<StudentPojo> studentPojoList) {
        this.studentPojoList = studentPojoList;
    }
}
