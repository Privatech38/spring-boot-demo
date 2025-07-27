package com.github.privatech.demo.persistence.repository;

import com.github.privatech.demo.persistence.entity.Package;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PackageRepository extends JpaRepository<Package, Long> {
}
