package com.FoodDelivery.service;

import java.awt.MenuItem;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.FoodDelivery.entity.MenuItems;
import com.FoodDelivery.entity.Restaurant;
import com.FoodDelivery.repository.MenuItemsRepository;

@Service
public class MenuItemsService {
	
	@Autowired
	private MenuItemsRepository menuItemsRepository;
	
	  // Save menu item
      public MenuItems save(MenuItems menuItems) {
    	  return menuItemsRepository.save(menuItems);
      }
      
      // Get all menu items
      public List<MenuItems> getAllMenuItems() {
          return menuItemsRepository.findAll();
      }
      
      // Get menu items by restaurant
      public List<MenuItems>getMenuByRestaurent(Restaurant restaurant){
    	  return menuItemsRepository.findByRestaurant(restaurant);
      }
      // Search menu items by name
      public List<MenuItems>searchMenuItems(String keyword){
    	  return menuItemsRepository.findByItemsNameContaining(keyword);
      }
	
      // Delete menu item
      public void deletedById(Long id) {
    	  menuItemsRepository.deleteById(id);
      }

}
