package com.db.service;

import com.db.entities.Student;
import com.db.repository.StudentRepository;
import com.db.Exception.ResourceNotFoundException;
import com.db.dto.StudentRequest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.*;

@Service
@RequiredArgsConstructor
public class StudentService {
	


private final StudentRepository studentRepo;

@Autowired
public StudentService(StudentRepository studentRepo) {
    this.studentRepo = studentRepo;
}


public Student create(StudentRequest req) {
    Student student = new Student();
    student.setName(req.getName());
    student.setEmail(req.getEmail());
    student.setDepartment(req.getDepartment());
 
    return studentRepo.save(student);
}




public Student get(Long id) {
    return studentRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + id));
}

public Student update(Long id, Student payload) {
    Student s = get(id);
    // email change allowed? If yes, check unique:
    if (!s.getEmail().equals(payload.getEmail()) && studentRepo.existsByEmail(payload.getEmail())) {
        throw new IllegalArgumentException("Email already in use");
    }
    s.setName(payload.getName());
    s.setEmail(payload.getEmail());
    s.setDepartment(payload.getDepartment());
    return studentRepo.save(s);
}

public void delete(Long id) {
    Student s = get(id);
    studentRepo.delete(s);
}



public List<Student> list() {
	// TODO Auto-generated method stub
	return studentRepo.findAll();
}
}