package com.FoodDelivery.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.FoodDelivery.entity.Order;
import com.FoodDelivery.entity.User;

public interface OrderRepository extends JpaRepository<Order, Long> {
	

    // Get all orders of a specific user
	List<Order> findByUser(User user);
	
	
	// Get orders by status (PLACED, DELIVERED, CANCELLED)
	 List<Order> findByStatus(String status);

}

