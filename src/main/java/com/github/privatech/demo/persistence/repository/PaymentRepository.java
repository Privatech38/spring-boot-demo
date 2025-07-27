package com.github.privatech.demo.persistence.repository;

import com.github.privatech.demo.persistence.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
