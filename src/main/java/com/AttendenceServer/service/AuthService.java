package com.AttendenceServer.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AttendenceServer.dto.UserDTO;
import com.AttendenceServer.entities.User;
import com.AttendenceServer.enums.UserRole;
import com.AttendenceServer.repository.UserRepository;
import jakarta.annotation.PostConstruct;

@Service
public class AuthService {
	
	@Autowired
	private UserRepository userRepository;
	
	@PostConstruct
	private void createAdminUser() {
		User optionalUser = userRepository.findByUserRole(UserRole.ADMIN);
		
		if(optionalUser == null) {
			User user = new User();
			
			user.setName("Admin");
			user.setEmail("admin@gmail.com");
			user.setUserRole(UserRole.ADMIN);
			user.setPassword("admin");
			
			userRepository.save(user);
			System.out.println("Admin User Created.");
		}else {
			System.out.println("Admin User Already exists.");
		}
	}
	
	public UserDTO login(UserDTO user) {
		Optional<User> dbUser = userRepository.findByEmail(user.getEmail());
		
		if(dbUser.isPresent() && user.getPassword().equals(dbUser.get().getPassword())) {
			return dbUser.get().getDto();
		}
		return null;
	}
}
