package com.example.tvmmicreoservices_orderservice.controller;

import com.example.tvmmicreoservices_orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderControleer {

    private final OrderService orderService;

    public OrderControleer(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{productId}")
    public String placeOrder(@PathVariable Long productId) {
        return orderService.placeOrder(productId);
    }
}