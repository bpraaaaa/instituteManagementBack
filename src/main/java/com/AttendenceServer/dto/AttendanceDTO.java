package com.AttendenceServer.dto;

import java.time.LocalDate;
import com.AttendenceServer.enums.AttendanceStatus;
import lombok.Data;

@Data
public class AttendanceDTO {
	
	private Long id;
	
	private LocalDate date;
	
	private AttendanceStatus attendanceStatus;
	
	private Long projectId;
	
	private String projectName;
	
	private Long studentId;
	
	private String studentName;
	
	private Long teacherId;
	
	private String teacherName;
}
