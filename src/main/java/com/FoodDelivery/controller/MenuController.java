package com.FoodDelivery.controller;

import java.awt.MenuItem;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FoodDelivery.entity.MenuItems;
import com.FoodDelivery.repository.MenuItemsRepository;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuItemsRepository menuItemRepository;

    @GetMapping("/{restaurantId}")
    public List<MenuItems> getMenu(@PathVariable Long restaurantId) {
        return menuItemRepository.findAll();
    }
}