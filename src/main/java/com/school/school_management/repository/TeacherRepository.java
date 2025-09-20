package com.school.school_management.repository;

import com.school.school_management.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Long>{

    Optional<Teacher> findBySubject(String subject);


}
