package com.db.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.db.entities.Organizer;

public interface OrganizerRepository extends JpaRepository<Organizer, Long> { }

