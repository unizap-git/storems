package com.ecommerce.storems.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StoreDTO {
    private Long id;
    private Long sellerId;
    private String storeName;
    private String storeUrl;
    private String description;
    private String logoUrl;
    private Boolean active;
}
