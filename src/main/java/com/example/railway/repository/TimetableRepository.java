package com.example.railway.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.railway.entity.Timetable;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {
	
}
