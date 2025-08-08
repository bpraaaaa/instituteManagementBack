package com.AttendenceServer.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AttendenceServer.dto.AttendanceDTO;
import com.AttendenceServer.entities.Attendence;
import com.AttendenceServer.entities.Project;
import com.AttendenceServer.entities.User;
import com.AttendenceServer.repository.AttendanceRepository;
import com.AttendenceServer.repository.ProjectRepository;
import com.AttendenceServer.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class AttendanceService {
	
	@Autowired
	private AttendanceRepository attendanceRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired  
	private ProjectRepository projectRepository;
	
	public AttendanceDTO markAttendance(AttendanceDTO dto) {
		Optional<User> optionalStudent = userRepository.findById(dto.getStudentId());
		Optional<User> optionalTeacher = userRepository.findById(dto.getTeacherId());
		Optional<Project> optionalProject = projectRepository.findById(dto.getProjectId());
		
		if(optionalStudent.isPresent() && optionalTeacher.isPresent() && optionalProject.isPresent()) {
			Attendence attendence = new Attendence();
			
			attendence.setDate(LocalDate.now());
			attendence.setAttendanceStatus(dto.getAttendanceStatus());
			attendence.setStudents(optionalStudent.get());
			attendence.setProject(optionalProject.get());
			attendence.setTeacher(optionalTeacher.get());
			
			return attendanceRepository.save(attendence).getDto();
		}else {
			throw new EntityNotFoundException("Some Related Entity Not Found");
		}
	}
	
	public List<AttendanceDTO> getAllAttendance() {
	    return attendanceRepository.findAll()
	        .stream()
	        .map(Attendence::getDto)
	        .collect(Collectors.toList());
	}
	
	public List<AttendanceDTO> getAttendanceByDate(LocalDate date) {
	    return attendanceRepository.findByDate(date)
	        .stream()
	        .map(Attendence::getDto)
	        .collect(Collectors.toList());
	}
	
	public AttendanceDTO updateAttendance(Long id, AttendanceDTO dto) {
	    Attendence attendance = attendanceRepository.findById(id)
	        .orElseThrow(() -> new EntityNotFoundException("Attendance not found with ID: " + id));

	    // Update attendance status
	    attendance.setAttendanceStatus(dto.getAttendanceStatus());

	    // Optionally update student, teacher, or project
	    if (dto.getStudentId() != null) {
	        User student = userRepository.findById(dto.getStudentId())
	            .orElseThrow(() -> new EntityNotFoundException("Student not found"));
	        attendance.setStudents(student);
	    }

	    if (dto.getTeacherId() != null) {
	        User teacher = userRepository.findById(dto.getTeacherId())
	            .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));
	        attendance.setTeacher(teacher);
	    }

	    if (dto.getProjectId() != null) {
	        Project project = projectRepository.findById(dto.getProjectId())
	            .orElseThrow(() -> new EntityNotFoundException("Project not found"));
	        attendance.setProject(project);
	    }

	    return attendanceRepository.save(attendance).getDto();
	}
	
	public AttendanceDTO updateAttendanceByDateAndStudent(LocalDate date, Long studentId, AttendanceDTO dto) {
	    Attendence attendance = attendanceRepository.findByDateAndStudentsId(date, studentId)
	        .orElseThrow(() -> new EntityNotFoundException("Attendance not found for student ID " + studentId + " on date " + date));

	    // Update attendance status
	    attendance.setAttendanceStatus(dto.getAttendanceStatus());

	    // Optionally update teacher or project
	    if (dto.getTeacherId() != null) {
	        User teacher = userRepository.findById(dto.getTeacherId())
	            .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));
	        attendance.setTeacher(teacher);
	    }

	    if (dto.getProjectId() != null) {
	        Project project = projectRepository.findById(dto.getProjectId())
	            .orElseThrow(() -> new EntityNotFoundException("Project not found"));
	        attendance.setProject(project);
	    }

	    return attendanceRepository.save(attendance).getDto();
	}
	
	 @Transactional 
	public String deleteAttendanceByDate(LocalDate date) {
	    List<Attendence> records = attendanceRepository.findAllByDate(date);
	    if (records.isEmpty()) {
	        throw new EntityNotFoundException("No attendance records found for date: " + date);
	    }
	    
	    attendanceRepository.deleteByDate(date);
		return "Attendance records deleted for date: " + date;
	}
	 
	 public List<AttendanceDTO> getAttendanceByStudentId(Long studentId) {
		    List<Attendence> attendances = attendanceRepository.findAllByStudentsId(studentId);
		    if (attendances.isEmpty()) {
		        throw new EntityNotFoundException("No attendance records found for student ID: " + studentId);
		    }
		    return attendances.stream()
		            .map(Attendence::getDto)
		            .collect(Collectors.toList());
		}
	
}
