package com.jumpstart.food_ordering_system.repository;


import com.jumpstart.food_ordering_system.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    // Custom query method to fetch menus belonging to a specific category
    List<Menu> findByCategoryId(Long categoryId);
}