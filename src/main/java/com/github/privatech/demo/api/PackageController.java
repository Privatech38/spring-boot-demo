package com.github.privatech.demo.api;

import com.github.privatech.demo.persistence.entity.Package;
import com.github.privatech.demo.service.PackageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/packages")
public class PackageController {

    private final PackageService packageService;

    public PackageController(PackageService packageService) {
        this.packageService = packageService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Package> getPackageById(Long id) {
        return packageService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Package> createPackage(Package pkg) {
        Package savedPackage = packageService.save(pkg);
        return ResponseEntity.status(201).body(savedPackage);
    }

}
