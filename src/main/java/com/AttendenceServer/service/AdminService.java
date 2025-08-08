package com.AttendenceServer.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AttendenceServer.dto.UserDTO;
import com.AttendenceServer.entities.Project;
import com.AttendenceServer.entities.User;
import com.AttendenceServer.enums.UserRole;
import com.AttendenceServer.repository.ProjectRepository;
import com.AttendenceServer.repository.UserRepository;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;

@Service
public class AdminService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ProjectRepository projectRepository;
	
	public UserDTO createUser(UserDTO dto) {
		boolean exists = userRepository.findByEmail(dto.getEmail()).isPresent();
		if(exists) {
			throw new EntityExistsException("User already exists");
		}
		Optional<Project> optionalProject = projectRepository.findById(dto.getProjectId());
		if(optionalProject.isPresent()) {
			User user = new User();
			user.setUserRole(dto.getUserRole());
			user.setPassword(dto.getPassword());
			user.setEmail(dto.getEmail());
			user.setName(dto.getName());
			user.setProject(optionalProject.get());
			User userCreated = userRepository.save(user);
			return userCreated.getDto();
		}
		throw new EntityNotFoundException("Project Not Found");
	}
	
	public List<UserDTO> getAllTeachers(){
		List<User> users = userRepository.findAllByUserRole(UserRole.TEACHER);
		return users.stream().map(User::getDto).collect(Collectors.toList());
	}
	
	public List<UserDTO> getAllStudents(){
		List<User> users = userRepository.findAllByUserRole(UserRole.STUDENT);
		return users.stream().map(User::getDto).collect(Collectors.toList());
	}
	
	public UserDTO updateUser(Long id, UserDTO dto) {
	    User user = userRepository.findById(id)
	        .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
	    
	    user.setName(dto.getName());
	    user.setEmail(dto.getEmail());
	    user.setPassword(dto.getPassword());
	    user.setUserRole(dto.getUserRole());

	    if (dto.getProjectId() != null) {
	        Project project = projectRepository.findById(dto.getProjectId())
	            .orElseThrow(() -> new EntityNotFoundException("Project not found with id: " + dto.getProjectId()));
	        user.setProject(project);
	    }

	    User updatedUser = userRepository.save(user);
	    return updatedUser.getDto();
	}

	public void deleteUser(Long id) {
	    if (!userRepository.existsById(id)) {
	        throw new EntityNotFoundException("User not found with id: " + id);
	    }
	    userRepository.deleteById(id);
	}
}
