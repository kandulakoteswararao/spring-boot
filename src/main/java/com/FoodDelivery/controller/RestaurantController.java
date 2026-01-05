package com.FoodDelivery.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FoodDelivery.entity.Restaurant;
import com.FoodDelivery.repository.RestaurantRepository;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {
	 @Autowired
	    private RestaurantRepository restaurantRepository;

	    @GetMapping
	    public List<Restaurant> getAllRestaurants() {
	        return restaurantRepository.findAll();
	    }
}
