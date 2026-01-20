package com.example.railway.service;

import java.util.List;

import com.example.railway.entity.Train;

public interface TrainService {

	List<Train> getAllTrains();
    Train getTrainById(Long trainId);
    Train saveTrain(Train train);
    void deleteTrain(Long trainId);
    Train updateTrain(Train trainDetails);
	Train updateTrain(Long long1, Train trainDetails);
    
    
	
	
	
}
