package com.example.tvmmicreoservices_inventry_service.repository;

import com.example.tvmmicreoservices_inventry_service.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository
        extends JpaRepository<Inventory, Long> {
}