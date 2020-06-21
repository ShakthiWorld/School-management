package com.school.Schoolmanagement.data.repository;

import com.school.Schoolmanagement.data.model.StudentCredsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentCredsRepository extends JpaRepository<StudentCredsEntity,String> {

    @Query("SELECT s from StudentCredsEntity s WHERE s.studId = ?1 AND s.username = ?2 AND s.password = ?3")
    public List<StudentCredsEntity> findByStudIdUsernamePassword(String studId, String username,
                                                                 String password);
}
