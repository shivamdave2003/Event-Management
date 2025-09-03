package com.db.repository;

//RegistrationRepository.java

import org.springframework.data.jpa.repository.JpaRepository;

import com.db.entities.Event;
import com.db.entities.Registration;
import com.db.entities.Student;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {
 boolean existsByStudentAndEvent(Student student, Event event);
 List<Registration> findByStudentId(Long studentId);
 List<Registration> findByEventId(Long eventId);
}
