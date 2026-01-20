package com.example.railway.serviceimp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.railway.entity.Station;
import com.example.railway.entity.Timetable;
import com.example.railway.repository.TimetableRepository;
import com.example.railway.service.TimetableService;

import java.util.List;
import java.util.Optional;

@Service
public class TimetableServiceImpl implements TimetableService {

    @Autowired
    private TimetableRepository timetableRepository;

    @Override
    public List<Timetable> getAllTimetables() {
        return timetableRepository.findAll();
    }

    @Override
    public Timetable getTimetableById(Long timetableId) {
        Optional<Timetable> timetable = timetableRepository.findById(timetableId);
        return timetable.orElse(null);
    }

    @Override
    public Timetable saveTimetable(Timetable timetable) {
        return timetableRepository.save(timetable);
    }

    @Override
    public void deleteTimetable(Long timetableId) {
        timetableRepository.deleteById(timetableId);
    }

	@Override	
	public Timetable updateTimetable(Long timetableId, Timetable timetable) {
		Timetable existingTimetable = timetableRepository.findById(timetableId)
                .orElse(timetable);
        existingTimetable.setTrain(timetable.getTrain());
        existingTimetable.setSourceStation(timetable.getSourceStation());
        existingTimetable.setDestinationStation(timetable.getDestinationStation());
        existingTimetable.setArrivalTime(timetable.setArrivalTime(null));
        existingTimetable.setDepartureTime(timetable.setDepartureTime(null));
        existingTimetable.setPrice(timetable.setPrice(0));
        
        return timetableRepository.save(existingTimetable);
		
	}

	@Override
	public Timetable getTimetableByTrainId(long trainId) {
		Optional<Timetable> timetable = timetableRepository.findById(trainId);
        return timetable.orElse(null);
	}

	
}

