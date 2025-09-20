package com.school.school_management.service;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import com.school.school_management.entity.Student;
import com.school.school_management.repository.StudentRepository;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){ this.repo = repo; }

    public List<Student> getAll(){ return repo.findAll(); }

    @Cacheable(value = "students", key = "#id")
    public Optional<Student> getById(Long id){ return repo.findById(id); }

    public Student create(Student s){ return repo.save(s); }

    @CacheEvict(value = "students", key = "#id")
    public Student update(Long id, Student s){ s.setId(id); return repo.save(s); }

    @CacheEvict(value = "students", key = "#id")
    public void delete(Long id){ repo.deleteById(id); }



}
