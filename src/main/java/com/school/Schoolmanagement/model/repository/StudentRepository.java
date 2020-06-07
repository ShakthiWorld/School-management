package com.school.Schoolmanagement.model.repository;

import com.school.Schoolmanagement.model.pojo.StudentEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends CrudRepository<StudentEntity,String> {

}
