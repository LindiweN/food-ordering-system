package com.jumpstart.food_ordering_system.controller;


import com.jumpstart.food_ordering_system.entity.Menu;
import com.jumpstart.food_ordering_system.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Allows our frontend to fetch this data safely
public class MenuController {

    private final MenuService menuService;

    @GetMapping
    public ResponseEntity<List<Menu>> getAllMenus() {
        return ResponseEntity.ok(menuService.getAllMenus());
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Menu>> getMenusByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(menuService.getMenusByCategory(categoryId));
    }
}
