package com.storage.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StockRequestDto {
    @NotBlank(message = "SKU cannot be blank")
    private String sku;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;
}