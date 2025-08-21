package com.github.privatech.demo.persistence.repository;

import com.github.privatech.demo.persistence.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
