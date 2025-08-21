package com.github.privatech.demo.persistence.repository;

import com.github.privatech.demo.persistence.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store, Long> {
}
