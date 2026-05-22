package com.storage.service.impl;

import com.storage.entity.Product;
import com.storage.repository.ProductRepository;
import com.storage.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void stockIn(String sku, int quantity, String username) {
        int updatedRows = productRepository.stockIn(sku, quantity);
        if (updatedRows == 0) {
            throw new RuntimeException("Product with SKU " + sku + " not found.");
        }
    }

    @Override
    public void stockOut(String sku, int quantity, String username) {
        int updatedRows = productRepository.stockOut(sku, quantity);
        if (updatedRows == 0) {
            throw new RuntimeException("Stock-out failed for SKU " + sku + ". Either product not found or insufficient stock.");
        }
    }

    @Override
    public String inspectInventory(String username) {
        List<Product> products = productRepository.findAll();
        long totalQuantity = products.stream().mapToLong(Product::getQuantity).sum();
        double totalValue = products.stream()
                .mapToDouble(p -> p.getQuantity() * (p.getPrice() != null ? p.getPrice() : 0.0))
                .sum();
        return "Total inventory quantity: " + totalQuantity + ", total value: " + totalValue;
    }

    @Override
    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product with ID " + id + " not found.");
        }
        productRepository.deleteById(id);
    }
}