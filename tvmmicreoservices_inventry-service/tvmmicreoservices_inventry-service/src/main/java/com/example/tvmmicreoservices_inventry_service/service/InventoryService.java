package com.example.tvmmicreoservices_inventry_service.service;

import com.example.tvmmicreoservices_inventry_service.model.Inventory;
import com.example.tvmmicreoservices_inventry_service.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InventoryService {

    @Autowired
    InventoryRepository repository;

        public Inventory checkStock(Long productId) {

        Optional<Inventory> inv = repository.findById(productId);

        return inv.get();
    }

    public String addProduct(Inventory inventory) {

        repository.save(inventory);

        return "Product Added";
    }

    public String updateProduct(Inventory inventory) {

        repository.save(inventory);

        return "Product Updated";
    }
}