package com.storage.service;

public interface InventoryService {
    void stockIn(String sku, int quantity, String username);
    void stockOut(String sku, int quantity, String username);
    String inspectInventory(String username);
    void deleteProduct(Long id, String username, String role); // Add role here
}