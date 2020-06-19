package com.school.Schoolmanagement.data.repository;

import com.school.Schoolmanagement.data.model.StudentCredsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentCredsRepository extends JpaRepository<StudentCredsRepository,String> {

    @Query("? from STUDENT_CREDS WHERE STUD_ID = ?1 AND USERNAME = ?2 AND PASSWORD = ?3")
    public List<StudentCredsEntity> findByStudIdUsernamePassword(String studId, String username,
                                                                 String password);
}
