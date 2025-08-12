package com.github.privatech.demo.service;

import com.github.privatech.demo.persistence.entity.Package;
import com.github.privatech.demo.persistence.repository.PackageRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PackageService {

    private final PackageRepository packageRepository;

    public PackageService(PackageRepository packageRepository) {
        this.packageRepository = packageRepository;
    }

    public Optional<Package> findById(Long id) {
        return packageRepository.findById(id);
    }

    public Package save(Package pkg) {
        return packageRepository.save(pkg);
    }

}
