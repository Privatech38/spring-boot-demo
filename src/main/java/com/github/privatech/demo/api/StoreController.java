package com.github.privatech.demo.api;

import com.github.privatech.demo.persistence.entity.Store;
import com.github.privatech.demo.service.StoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stores")
public class StoreController {

    private final StoreService storeService;

    public StoreController(StoreService storeService) {
        this.storeService = storeService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Store> getStoreById(Long id) {
        return storeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Iterable<Store>> getAllStores() {
        Iterable<Store> stores = storeService.findAll();
        return ResponseEntity.ok(stores);
    }

    @PostMapping
    public ResponseEntity<Store> createStore(Store store) {
        Store savedStore = storeService.save(store);
        return ResponseEntity.status(201).body(savedStore);
    }

}
