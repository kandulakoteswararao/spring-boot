package com.FoodDelivery.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FoodDelivery.entity.Restaurant;
import com.FoodDelivery.repository.RestaurantRepository;

@Service
public class RestaurantService {
	
	@Autowired
	private RestaurantRepository restaurantRepository;
    
	// Save restaurant
    public Restaurant save(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    // Get all restaurants
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    // Get restaurant by ID
    public Optional<Restaurant> getById(Long id) {
        return restaurantRepository.findById(id);
    }

    // Search by location
    public List<Restaurant> getByLocation(String location) {
        return restaurantRepository.findByLocation(location);
    }

    // Search by name keyword
    public List<Restaurant> searchByName(String keyword) {
        return restaurantRepository.findByNameContaining(keyword);
    }

    // Delete restaurant
    public void deleteById(Long id) {
        restaurantRepository.deleteById(id);
    }

}
