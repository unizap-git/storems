package com.ecommerce.storems.repository;

import com.ecommerce.storems.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StoreRepository extends JpaRepository<Store, Long> {
    Optional<Store> findByStoreUrl(String storeUrl);
    List<Store> findBySellerId(Long sellerId);
    boolean existsByStoreUrl(String storeUrl);
}
