package com.AttendenceServer.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AttendenceServer.dto.ProjectDTO;
import com.AttendenceServer.entities.Project;
import com.AttendenceServer.repository.ProjectRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProjectService {
	
	@Autowired
	private ProjectRepository projectRepository;
	
	public ProjectDTO addProject(ProjectDTO dto) {
		Project project = new Project();
		project.setName(dto.getName());
		project.setDuration(dto.getDuration());
		project.setStartDate(dto.getStartDate());
		
		return projectRepository.save(project).getDto();
	}
	
	public List<ProjectDTO> getAllProjects(){
		return projectRepository.findAll().stream().map(Project::getDto).collect(Collectors.toList());
	}
	
	public ProjectDTO updateProject(Long id, ProjectDTO dto) {
	    Project project = projectRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));

	    project.setName(dto.getName());
	    project.setDuration(dto.getDuration());
	    project.setStartDate(dto.getStartDate());

	    return projectRepository.save(project).getDto();
	}
	
	public Project getProjectById(Long projectId) {
	    return projectRepository.findById(projectId)
	            .orElseThrow(() -> new EntityNotFoundException("Project not found with ID: " + projectId));

	}
}
