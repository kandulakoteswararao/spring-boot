package com.FoodDelivery.repository;

import java.awt.MenuItem;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.FoodDelivery.entity.MenuItems;
import com.FoodDelivery.entity.Restaurant;

public interface MenuItemsRepository extends JpaRepository<MenuItems, Long> {
    
	//custom quarys methodes
	List<MenuItems>findByRestaurant(Restaurant restaurant);
	
	 List<MenuItems> findByItemsNameContaining(String keyword);
	
}
