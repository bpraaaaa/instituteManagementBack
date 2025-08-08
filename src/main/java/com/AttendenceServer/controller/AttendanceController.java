package com.AttendenceServer.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.AttendenceServer.dto.AttendanceDTO;
import com.AttendenceServer.service.AttendanceService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {
	
	@Autowired
	private AttendanceService attendanceService;
	
	@PostMapping("/students/{projectId}")
	public ResponseEntity<?> markAttendance(@RequestBody AttendanceDTO dto){
		try {
			return ResponseEntity.ok(attendanceService.markAttendance(dto));
		}catch(Exception e){
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@GetMapping("/students")
	public ResponseEntity<?> getAllAttendance() {
	    try {
	        return ResponseEntity.ok(attendanceService.getAllAttendance());
	    } catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
	    }
	}
	
	@GetMapping("/students/by-date")
	public ResponseEntity<?> getAttendanceByDate(@RequestParam String date){
		try {
			LocalDate localDate = LocalDate.parse(date);
			return ResponseEntity.ok(attendanceService.getAttendanceByDate(localDate));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid date format or internal error");
			
		}
	}
	
	@PutMapping("/students/update/{id}")
	public ResponseEntity<?> updateAttendance(@PathVariable Long id, @RequestBody AttendanceDTO dto) {
	    try {
	        return ResponseEntity.ok(attendanceService.updateAttendance(id, dto));
	    } catch (EntityNotFoundException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	    } catch (Exception e) {
	    	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unable to update attendance");
		}
	}
	
	@PutMapping("/students/update-by-date")
	public ResponseEntity<?> updateAttendanceByDateAndStudent(
	        @RequestParam String date,
	        @RequestParam Long studentId,
	        @RequestBody AttendanceDTO dto) {
	    try {
	        LocalDate localDate = LocalDate.parse(date);  // format: yyyy-MM-dd
	        AttendanceDTO updated = attendanceService.updateAttendanceByDateAndStudent(localDate, studentId, dto);
	        return ResponseEntity.ok(updated);
	    } catch (EntityNotFoundException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	    } catch (Exception e) {        
	    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request: " + e.getMessage());
		}
	}
	
	@DeleteMapping("/students/delete-by-date")
	public ResponseEntity<?> deleteAttendanceByDate(@RequestParam String date) {
	    try {
	        LocalDate localDate = LocalDate.parse(date);  // Format: yyyy-MM-dd
	        String result = attendanceService.deleteAttendanceByDate(localDate);
	        return ResponseEntity.ok(result);
	    } catch (EntityNotFoundException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	    }catch (Exception e) {
	    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid request: " + e.getMessage());

		}
	}
	
	@GetMapping("/students/by-student/{studentId}")
	public ResponseEntity<?> getAttendanceByStudentId(@PathVariable Long studentId) {
	    try {
	        return ResponseEntity.ok(attendanceService.getAttendanceByStudentId(studentId));
	    } catch (EntityNotFoundException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	    } catch (Exception e) {       
	    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something went wrong");

		}
	}
	
	
	
}
