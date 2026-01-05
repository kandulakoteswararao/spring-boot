package com.FoodDelivery.repository;

import java.lang.classfile.ClassFile.Option;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.FoodDelivery.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	//for login
	Optional<User> findByEmail(String email);
	
	//for checking duplicate email during registration
	 boolean existsByEmail(String email);

	 
}