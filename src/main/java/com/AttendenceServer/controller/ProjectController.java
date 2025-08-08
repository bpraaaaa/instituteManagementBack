package com.AttendenceServer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AttendenceServer.dto.ProjectDTO;
import com.AttendenceServer.entities.Project;
import com.AttendenceServer.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {
	
	@Autowired
	private ProjectService projectService;
	
	@PostMapping("/add")
	public ResponseEntity<?> addProject(@RequestBody ProjectDTO dto){
		try {
			return ResponseEntity.ok(projectService.addProject(dto));
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@GetMapping("/all")
	public ResponseEntity<?> getAllProjects(){
		try {
			return ResponseEntity.ok(projectService.getAllProjects());
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateProject(@PathVariable Long id, @RequestBody ProjectDTO dto){
		
		try {
			return ResponseEntity.ok(projectService.updateProject(id, dto));
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@GetMapping("/{projectId}")
    public ResponseEntity<?> getProjectById(@PathVariable Long projectId){
		try {
			 Project project = projectService.getProjectById(projectId);
	            return ResponseEntity.ok(project);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		}
	}
	
}
