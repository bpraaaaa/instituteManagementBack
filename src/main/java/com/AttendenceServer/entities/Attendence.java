package com.AttendenceServer.entities;

import java.time.LocalDate;

import com.AttendenceServer.dto.AttendanceDTO;
import com.AttendenceServer.enums.AttendanceStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Attendence {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private LocalDate date;
	
	private AttendanceStatus attendanceStatus;
	
	@ManyToOne
	private Project project;
	
	@ManyToOne
	private User students;
	
	@ManyToOne
	private User teacher;
	
	public AttendanceDTO getDto() {
		AttendanceDTO dto = new AttendanceDTO();
		
		dto.setId(id);
		dto.setDate(date);
		dto.setAttendanceStatus(attendanceStatus);
		
		dto.setProjectId(project.getId());
		dto.setProjectName(project.getName());
		
		dto.setStudentId(students.getId());
		dto.setStudentName(students.getName());
		
		dto.setTeacherId(teacher.getId());
		dto.setTeacherName(teacher.getName());
		
		return dto;
	}
}
