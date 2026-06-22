package com.jumpstart.food_ordering_system.controller;


import com.jumpstart.food_ordering_system.entity.Order;
import com.jumpstart.food_ordering_system.service.OrderService;
import com.jumpstart.food_ordering_system.service.OrderService.OrderItemRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*") // Allows our frontend file to make API requests smoothly
public class OrderController {

    @Autowired
    private OrderService orderService;

    // 1. Endpoint to place a new order
    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody OrderCreationPayload payload) {
        Order completedOrder = orderService.createOrder(payload.getCustomerName(), payload.getItems());
        return ResponseEntity.ok(completedOrder);
    }

    // 2. Endpoint to fetch all orders for an admin overview dashboard
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // Helper class to map incoming nested JSON request payload structure
    public static class OrderCreationPayload {
        private String customerName;
        private List<OrderItemRequest> items;

        // Getters and Setters
        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }
        public List<OrderItemRequest> getItems() { return items; }
        public void setItems(List<OrderItemRequest> items) { this.items = items; }
    }
}