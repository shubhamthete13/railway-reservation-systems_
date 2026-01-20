package com.example.railway.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.railway.entity.Station;

@Service
public interface StationService {

	List<Station> getAllStations();
    Station getStationById(Long stationId);
    Station saveStation(Station station);
    void deleteStation(Long stationId);
	Station updateStation(Long stationId, Station stationDetails);

}
