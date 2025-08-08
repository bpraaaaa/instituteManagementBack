package com.AttendenceServer.dto;

import com.AttendenceServer.enums.UserRole;
import com.fasterxml.jackson.annotation.JsonFormat;


import lombok.Data;

@Data
public class UserDTO {
	
	private Long id;
	
	private String email;
	
	private String password;
	
	private String name;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING)
	private UserRole userRole;
	
	private Long projectId;
	
	private String projectName;
}
