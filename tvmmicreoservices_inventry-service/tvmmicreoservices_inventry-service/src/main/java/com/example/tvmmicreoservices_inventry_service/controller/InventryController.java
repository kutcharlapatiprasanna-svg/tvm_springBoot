package com.example.tvmmicreoservices_inventry_service.controller;

import com.example.tvmmicreoservices_inventry_service.model.Inventory;
import com.example.tvmmicreoservices_inventry_service.service.InventoryService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventryController {

    private final InventoryService inventoryService;

    public InventryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{productId}")
    public Inventory checkInvetnry(@PathVariable Long productId) {

        //System.out.println("checking inventry for productId:" + productId);

        return inventoryService.checkStock(productId);
    }

    @PostMapping
    public String addProduct(@RequestBody Inventory inventory) {
        return inventoryService.addProduct(inventory);
    }

    @PutMapping
    public String updateProduct(@RequestBody Inventory inventory) {
        return inventoryService.updateProduct(inventory);
    }
}