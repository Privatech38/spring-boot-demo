package com.github.privatech.demo.service;

import com.github.privatech.demo.persistence.entity.Store;
import com.github.privatech.demo.persistence.repository.StoreRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StoreService {

    private final StoreRepository storeRepository;

    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    public Optional<Store> findById(Long id) {
        return storeRepository.findById(id);
    }

    public Store save(Store store) {
        return storeRepository.save(store);
    }

    public void deleteById(Long id) {
        storeRepository.deleteById(id);
    }

    public Iterable<Store> findAll() {
        return storeRepository.findAll();
    }

    public boolean existsById(Long id) {
        return storeRepository.existsById(id);
    }

    public long count() {
        return storeRepository.count();
    }

    public void delete(Store store) {
        storeRepository.delete(store);
    }

}
