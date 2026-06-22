package com.jumpstart.food_ordering_system.service;


import com.jumpstart.food_ordering_system.entity.Order;
import com.jumpstart.food_ordering_system.entity.OrderItem;
import com.jumpstart.food_ordering_system.entity.Menu;
import com.jumpstart.food_ordering_system.repository.OrderRepository;
import com.jumpstart.food_ordering_system.repository.OrderItemRepository;
import com.jumpstart.food_ordering_system.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private MenuRepository menuRepository;

    // Fetch all records for the management view
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Business Logic to create a full transaction order with items
    @Transactional
    public Order createOrder(String customerName, List<OrderItemRequest> itemsRequest) {
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setTotalPrice(BigDecimal.ZERO); // We will calculate this dynamically

        // 1. Save the parent order structure first to generate an ID
        Order savedOrder = orderRepository.save(order);
        BigDecimal computedTotal = BigDecimal.ZERO;

        // 2. Loop through each item incoming from the request
        for (OrderItemRequest request : itemsRequest) {
            Menu menu = menuRepository.findById(request.getMenuId())
                    .orElseThrow(() -> new RuntimeException("Menu item not found with ID: " + request.getMenuId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setMenu(menu);
            orderItem.setQuantity(request.getQuantity());

            // Lock in the item price at this specific moment
            orderItem.setPrice(menu.getPrice());
            orderItemRepository.save(orderItem);

            // Calculate running total: runningTotal += (price * quantity)
            BigDecimal itemTotal = menu.getPrice().multiply(BigDecimal.valueOf(request.getQuantity()));
            computedTotal = computedTotal.add(itemTotal);
        }

        // 3. Update the parent order with the final computed total cost
        savedOrder.setTotalPrice(computedTotal);
        return orderRepository.save(savedOrder);
    }

    // Simple Data Transfer Object helper class to map incoming JSON structure
    public static class OrderItemRequest {
        private Long menuId;
        private Integer quantity;

        // Getters and Setters
        public Long getMenuId() { return menuId; }
        public void setMenuId(Long menuId) { this.menuId = menuId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }
}