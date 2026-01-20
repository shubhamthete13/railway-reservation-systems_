package com.example.railway.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.railway.entity.Train;

public interface TrainRepository extends JpaRepository<Train, Long> {

	
	
}
