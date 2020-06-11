package com.school.Schoolmanagement.data.repository;

import com.school.Schoolmanagement.data.model.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,String> {

    public Optional<StudentEntity> findById(String id);
}
