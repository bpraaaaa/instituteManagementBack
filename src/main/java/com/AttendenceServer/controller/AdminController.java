package com.AttendenceServer.controller;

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
import org.springframework.web.bind.annotation.RestController;

import com.AttendenceServer.dto.UserDTO;
import com.AttendenceServer.service.AdminService;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
	
	@Autowired
	private AdminService adminService;
	
	@PostMapping("/create-user")
	public ResponseEntity<?> signupUser(@RequestBody UserDTO dto){
		try {
			UserDTO createdUser = adminService.createUser(dto);
			return new ResponseEntity<>(createdUser, HttpStatus.OK);
		}catch(EntityExistsException | EntityNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_ACCEPTABLE); 
		}catch(Exception e) {
			return new ResponseEntity<>("User not created, come again later", HttpStatus.NOT_ACCEPTABLE);
		}
	}
	
	@GetMapping("/teachers")
	public ResponseEntity<?> getAllTeachers(){
		try {
			return ResponseEntity.ok(adminService.getAllTeachers());
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@GetMapping("/students")
	public ResponseEntity<?> getAllStudents(){
		try {
			return ResponseEntity.ok(adminService.getAllStudents());
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@PutMapping("/update-user/{id}")
	public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody UserDTO dto){
	    try {
	        return new ResponseEntity<>(adminService.updateUser(id, dto), HttpStatus.OK);
	    } catch(EntityNotFoundException e) {
	        return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
	    } catch(Exception e) {
	        return new ResponseEntity<>("User not updated", HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}

	@DeleteMapping("delete-user/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable Long id){
		try {
			adminService.deleteUser(id);
			return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
		} catch (EntityNotFoundException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
		}catch (Exception e) {
			return new ResponseEntity<>("User not deleted", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}


}
