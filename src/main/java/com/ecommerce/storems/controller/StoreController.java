package com.ecommerce.storems.controller;

import com.ecommerce.storems.dto.CreateStoreRequest;
import com.ecommerce.storems.dto.StoreDTO;
import com.ecommerce.storems.service.StoreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stores")
@CrossOrigin(origins = "*")
public class StoreController {

    @Autowired
    private StoreService storeService;

    @PostMapping
    public ResponseEntity<StoreDTO> createStore(@Valid @RequestBody CreateStoreRequest request) {
        try {
            StoreDTO store = storeService.createStore(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(store);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreDTO> getStoreById(@PathVariable Long id) {
        try {
            StoreDTO store = storeService.getStoreById(id);
            return ResponseEntity.ok(store);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/url/{storeUrl}")
    public ResponseEntity<StoreDTO> getStoreByUrl(@PathVariable String storeUrl) {
        try {
            StoreDTO store = storeService.getStoreByUrl(storeUrl);
            return ResponseEntity.ok(store);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<List<StoreDTO>> getStoresBySellerId(@PathVariable Long sellerId) {
        List<StoreDTO> stores = storeService.getStoresBySellerId(sellerId);
        return ResponseEntity.ok(stores);
    }

    @GetMapping
    public ResponseEntity<List<StoreDTO>> getAllStores() {
        List<StoreDTO> stores = storeService.getAllStores();
        return ResponseEntity.ok(stores);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StoreDTO> updateStore(@PathVariable Long id,
                                                 @Valid @RequestBody CreateStoreRequest request) {
        try {
            StoreDTO store = storeService.updateStore(id, request);
            return ResponseEntity.ok(store);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStore(@PathVariable Long id) {
        try {
            storeService.deleteStore(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
