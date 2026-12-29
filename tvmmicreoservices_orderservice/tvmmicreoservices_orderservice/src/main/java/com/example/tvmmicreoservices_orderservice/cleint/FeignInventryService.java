package com.example.tvmmicreoservices_orderservice.cleint;

import com.example.tvmmicreoservices_orderservice.dto.Inventory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "inventry-service",
        url = "http://localhost:8081"
)
public interface FeignInventryService {

    // Check inventory
    @GetMapping("/inventory/{productId}")
    Inventory getInventry(@PathVariable("productId") Long productId);

    // Update inventory
    @PutMapping("/inventory")
    String updateInventory(@RequestBody Inventory inventory);
}