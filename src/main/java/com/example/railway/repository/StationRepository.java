package com.example.railway.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.railway.entity.Station;

public interface StationRepository extends JpaRepository<Station, Long>{

}
