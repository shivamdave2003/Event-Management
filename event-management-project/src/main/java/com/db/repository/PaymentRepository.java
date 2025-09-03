package com.db.repository;

//PaymentRepository.java
import org.springframework.data.jpa.repository.JpaRepository;

import com.db.entities.Payment;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
 Optional<Payment> findByRegistrationId(Long registrationId);
}
