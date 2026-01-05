package com.FoodDelivery.service;

import java.lang.classfile.ClassFile.Option;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.FoodDelivery.entity.User;
import com.FoodDelivery.repository.UserRepository;

@Service
public class UserService {
    
	@Autowired
	private UserRepository userRepository;
	
	public User register(User user) {
		return userRepository.save(user);
	}
	
	public Optional<User> findByEmail(String email){
		return userRepository.findByEmail(email);
	}
	

    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
	
	
}
