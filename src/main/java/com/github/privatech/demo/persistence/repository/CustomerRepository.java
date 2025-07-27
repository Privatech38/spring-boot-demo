package com.github.privatech.demo.persistence.repository;

import com.github.privatech.demo.persistence.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
