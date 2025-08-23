package com.github.privatech.demo.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Store {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String description;
    private String avatarUrl;

    @OneToMany
    private List<Package> packages;
    @OneToMany
    private List<Category> categories;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public List<Package> getPackages() {
        return packages;
    }

    public List<Category> getCategories() {
        return categories;
    }
}
