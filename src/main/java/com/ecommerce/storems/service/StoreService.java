package com.ecommerce.storems.service;

import com.ecommerce.storems.dto.CreateStoreRequest;
import com.ecommerce.storems.dto.StoreDTO;
import com.ecommerce.storems.model.Store;
import com.ecommerce.storems.repository.StoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StoreService {

    @Autowired
    private StoreRepository storeRepository;

    public StoreDTO createStore(CreateStoreRequest request) {
        if (storeRepository.existsByStoreUrl(request.getStoreUrl())) {
            throw new RuntimeException("Store URL already exists");
        }

        Store store = new Store();
        store.setSellerId(request.getSellerId());
        store.setStoreName(request.getStoreName());
        store.setStoreUrl(request.getStoreUrl());
        store.setDescription(request.getDescription());
        store.setLogoUrl(request.getLogoUrl());
        store.setActive(true);

        store = storeRepository.save(store);
        return convertToDTO(store);
    }

    public StoreDTO getStoreById(Long id) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Store not found"));
        return convertToDTO(store);
    }

    public StoreDTO getStoreByUrl(String storeUrl) {
        Store store = storeRepository.findByStoreUrl(storeUrl)
                .orElseThrow(() -> new RuntimeException("Store not found"));
        return convertToDTO(store);
    }

    public List<StoreDTO> getStoresBySellerId(Long sellerId) {
        return storeRepository.findBySellerId(sellerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<StoreDTO> getAllStores() {
        return storeRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public StoreDTO updateStore(Long id, CreateStoreRequest request) {
        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Store not found"));

        if (!store.getStoreUrl().equals(request.getStoreUrl()) &&
            storeRepository.existsByStoreUrl(request.getStoreUrl())) {
            throw new RuntimeException("Store URL already exists");
        }

        store.setStoreName(request.getStoreName());
        store.setStoreUrl(request.getStoreUrl());
        store.setDescription(request.getDescription());
        store.setLogoUrl(request.getLogoUrl());

        store = storeRepository.save(store);
        return convertToDTO(store);
    }

    public void deleteStore(Long id) {
        if (!storeRepository.existsById(id)) {
            throw new RuntimeException("Store not found");
        }
        storeRepository.deleteById(id);
    }

    private StoreDTO convertToDTO(Store store) {
        StoreDTO dto = new StoreDTO();
        dto.setId(store.getId());
        dto.setSellerId(store.getSellerId());
        dto.setStoreName(store.getStoreName());
        dto.setStoreUrl(store.getStoreUrl());
        dto.setDescription(store.getDescription());
        dto.setLogoUrl(store.getLogoUrl());
        dto.setActive(store.getActive());
        return dto;
    }
}
