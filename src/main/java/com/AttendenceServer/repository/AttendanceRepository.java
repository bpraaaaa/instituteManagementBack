package com.AttendenceServer.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.AttendenceServer.entities.Attendence;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendence, Long>{
	
	List<Attendence> findByDate(LocalDate date);
	
	Optional<Attendence> findByDateAndStudentsId(LocalDate date, Long studentId);
	
	void deleteByDate(LocalDate date);

	List<Attendence> findAllByDate(LocalDate date);
	
	List<Attendence> findAllByStudentsId(Long studentId);
	
}
