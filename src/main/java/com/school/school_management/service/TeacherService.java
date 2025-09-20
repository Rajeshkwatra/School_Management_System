package com.school.school_management.service;

import com.school.school_management.entity.Teacher;
import com.school.school_management.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    // Create / Save Teacher
    public Teacher saveTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // Get All Teachers
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    // Get Teacher by ID
    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    // Update Teacher
    public Teacher updateTeacher(Long id, Teacher teacherDetails) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id " + id));

        // ✅ These methods now exist in Teacher.java
        teacher.setName(teacherDetails.getName());
        teacher.setSubject(teacherDetails.getSubject());

        return teacherRepository.save(teacher);
    }

    // Delete Teacher
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}
