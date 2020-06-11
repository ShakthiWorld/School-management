package com.school.Schoolmanagement.pojo;

import com.school.Schoolmanagement.data.model.StudentEntity;

public class StudentResponse {

    public StudentResponse(StudentPojo[] studentPojoList) {
        this.studentPojoList = studentPojoList;
    }
    private StudentPojo[] studentPojoList;
    public StudentPojo[] getStudentPojoList() {
        return studentPojoList;
    }

    public void setStudentPojoList(StudentPojo[] studentPojoList) {
        this.studentPojoList = studentPojoList;
    }
}
