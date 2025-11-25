package com.ecommerce.storems.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateStoreRequest {
    @NotNull
    private Long sellerId;

    @NotBlank
    private String storeName;

    @NotBlank
    private String storeUrl;

    private String description;
    private String logoUrl;
}
