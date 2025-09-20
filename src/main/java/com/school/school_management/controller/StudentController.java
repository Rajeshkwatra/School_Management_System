package com.school.school_management.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;
import com.school.school_management.entity.Student;
import com.school.school_management.kafka.ProducerService;
import com.school.school_management.service.StudentService;


@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService svc;
    public StudentController(StudentService svc){ this.svc = svc; }

    @Autowired
    private ProducerService producer;


    @GetMapping public List<Student> all(){ return svc.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable Long id){
        return svc.getById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student s){
        Student created = svc.create(s);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student s){ return svc.update(id,s); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){ svc.delete(id); return ResponseEntity.noContent().build(); }
}

