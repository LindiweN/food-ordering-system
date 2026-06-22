package com.jumpstart.food_ordering_system.service;


import com.jumpstart.food_ordering_system.entity.Menu;
import java.util.List;

public interface MenuService {
    List<Menu> getAllMenus();
    List<Menu> getMenusByCategory(Long categoryId);
}