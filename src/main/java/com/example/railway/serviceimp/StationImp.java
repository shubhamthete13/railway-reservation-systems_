package com.example.railway.serviceimp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.railway.entity.Station;
import com.example.railway.repository.StationRepository;
import com.example.railway.service.StationService;


@Service
public class StationImp implements StationService {

	@Autowired
	StationRepository stationRepository;
//	@Override
//	public List<Station> getAllStation() {
//		return stationRepository.findAll();
//	}
//	@Override
//	public Station getStationById(int station_id) {
//		return stationRepository.findById(station_id).get();
//	}
//	@Override
//	public Station saveStation(Station station) {
//		return stationRepository.save(station);
//	}
//	@Override
//	public Station updateStation(int station_id, Station station) {
//		
//		Station station1= stationRepository.findById(station_id).get();
//		station1.setName(station.getName());
//		station1.setStationCode(station.getStationCode());
//		station1.setCity(station.getCity());
//		station1.setState(station.getState());
//		return stationRepository.save(station1);
//	}
//	@Override
//	public void deleteStation(int station_id) {
//		stationRepository.deleteById(station_id);
//		System.out.println("Station Deleted");	
//	}
//	
	
	@Override
    public List<Station> getAllStations() {
        return stationRepository.findAll();
    }

    @Override
    public Station getStationById(Long stationId) {
        Optional<Station> station = stationRepository.findById(stationId);
        return station.orElseThrow(() -> new RuntimeException("Station not found with id " + stationId));
    }

    @Override
    public Station saveStation(Station station) {
        return stationRepository.save(station);
    }

    @Override
    public void deleteStation(Long stationId) {
        stationRepository.deleteById(stationId);
    }

    @Override
    public Station updateStation(Long stationId, Station stationDetails) {
        Station existingStation = stationRepository.findById(stationId)
                .orElseThrow(() -> new RuntimeException("Station not found with id " + stationId));

        existingStation.setName(stationDetails.getName()); // Assuming there is a location field
        return stationRepository.save(existingStation);
    }

	
	
}
