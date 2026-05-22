package com.storage.controller;

import com.storage.dto.StockRequestDto;
import com.storage.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(@RequestHeader("X-User") String username,
                                          @RequestHeader("X-Role") String role,
                                          @Valid @RequestBody StockRequestDto request) {
        inventoryService.stockIn(request.getSku(), request.getQuantity(), username);
        return ResponseEntity.ok("Stock-in successful.");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(@RequestHeader("X-User") String username,
                                           @RequestHeader("X-Role") String role,
                                           @Valid @RequestBody StockRequestDto request) {
        inventoryService.stockOut(request.getSku(), request.getQuantity(), username);
        return ResponseEntity.ok("Stock-out successful.");
    }

    @GetMapping("/inspect")
    public ResponseEntity<String> inspectInventory(@RequestHeader("X-User") String username,
                                                   @RequestHeader("X-Role") String role) {
        String report = inventoryService.inspectInventory(username);
        return ResponseEntity.ok(report);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@RequestHeader("X-User") String username,
                                                @RequestHeader("X-Role") String role,
                                                @PathVariable Long id) {
        inventoryService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Product deleted successfully.");
    }
}