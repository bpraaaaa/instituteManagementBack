package com.AttendenceServer.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AttendenceServer.dto.UserDTO;
import com.AttendenceServer.entities.User;
import com.AttendenceServer.enums.UserRole;
import com.AttendenceServer.repository.UserRepository;

@Service
public class TeacherService {
	
	@Autowired
	private UserRepository userRepository;
	
	public List<UserDTO> getAllStudentsByProject(Long projectId){
		List<User> users = userRepository.findAllByProjectIdAndUserRole(projectId, UserRole.STUDENT);
		return users.stream().map(User::getDto).collect(Collectors.toList());
	}
}
