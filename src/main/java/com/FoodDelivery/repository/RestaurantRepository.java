package com.FoodDelivery.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.FoodDelivery.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> { 
	
	// Search restaurants by location
	List<Restaurant>findByLocation(String location);
	
	
	  // Search restaurants by name keyword
	List<Restaurant> findByNameContaining(String keyword);

}
