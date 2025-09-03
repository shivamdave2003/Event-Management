package com.db.repository;

//EventRepository.java

import org.springframework.data.jpa.repository.JpaRepository;

import com.db.entities.Event;

public interface EventRepository extends JpaRepository<Event, Long> { }
