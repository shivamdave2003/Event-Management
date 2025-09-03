package com.db.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.db.dto.StudentRequest;
import com.db.entities.Student;
import com.db.service.StudentService;

import jakarta.validation.Valid;
import lombok.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private final StudentService studentService;

	  public StudentController(StudentService studentService) {
	        this.studentService = studentService;
	    }
	

    @PostMapping
    public ResponseEntity<Student> create( @RequestBody StudentRequest s) {
        Student saved = studentService.create(s);
        return ResponseEntity.created(URI.create("/api/students/" + saved.getId())).body(saved);
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) {
        return studentService.get(id);
    }

    @GetMapping
    public List<Student> list() {
        return studentService.list();
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,@RequestBody Student s) {
        return studentService.update(id, s);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
