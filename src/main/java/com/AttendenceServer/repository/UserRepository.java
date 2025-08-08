package com.AttendenceServer.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.AttendenceServer.entities.User;
import com.AttendenceServer.enums.UserRole;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	
	User findByUserRole(UserRole role);
	
	Optional<User> findByEmail(String Email);
	
	List<User> findAllByUserRole(UserRole userRole);
	
	List<User> findAllByProjectIdAndUserRole(Long projectId, UserRole userRole);
}
