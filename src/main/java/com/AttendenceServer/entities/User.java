package com.AttendenceServer.entities;

import com.AttendenceServer.dto.UserDTO;
import com.AttendenceServer.enums.UserRole;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String email;
	
	private String password;
	
	private String name;
	
	private UserRole userRole;
	
	@ManyToOne
	private Project project;
	
	public UserDTO getDto() {
		UserDTO dto = new UserDTO();
		
		dto.setId(id);
		dto.setName(name);
		dto.setUserRole(userRole);
		dto.setEmail(email);
		if(project != null) {
			dto.setProjectId(project.getId());
			dto.setProjectName(project.getName());
		}
		
		return dto;
	}
}
