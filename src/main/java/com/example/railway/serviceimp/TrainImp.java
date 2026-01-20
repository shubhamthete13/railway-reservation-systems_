package com.example.railway.serviceimp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.railway.entity.Train;
import com.example.railway.repository.TrainRepository;
import com.example.railway.service.TrainService;

@Service
public class TrainImp implements TrainService{

	@Autowired
	TrainRepository trainRepository;
	
//	@Override
//	public List<Train> getAllTrains() {
//		return trainRepository.findAll();
//	}
//
//	@Override
//	public Train getTrainById(int train_id) {
//		return trainRepository.findById(train_id).get();
//	}
//
//	@Override
//	public Train saveTrain(Train train) {
//		return trainRepository.save(train);
//	}
//
//	@Override
//	public Train updateTrain(int train_id, Train trainDetails) {
//		Train train= trainRepository.findById(train_id).get();
//		train.setTrainName(trainDetails.getTrainName());
//		train.setSource(trainDetails.getSource());
//		train.setDestination(trainDetails.getDestination());
//		train.setDepartureTime(trainDetails.getDepartureTime());
//		train.setArrivalTime(trainDetails.getArrivalTime());
//		train.setTotalSeats(trainDetails.getTotalSeats());
//		train.setAvailableSeats(trainDetails.getAvailableSeats());
//		return trainRepository.save(train);
//	}
//
//	@Override
//	public void deleteTrain(int train_id) {
//		trainRepository.deleteById(train_id);
//		System.out.println("Train Deleted");
//	}

    @Override
    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }

    @Override
    public Train getTrainById(Long trainId) {
        Optional<Train> train = trainRepository.findById(trainId);
        return train.orElse(null);    }

    @Override
    public Train saveTrain(Train train) {
        return trainRepository.save(train);
    }

    @Override
    public void deleteTrain(Long trainId) {
        trainRepository.deleteById(trainId);
    }

    

	@Override
	public Train updateTrain(Long long1, Train trainDetails) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Train updateTrain(Train trainDetails) {
		// TODO Auto-generated method stub
		return null;
	}

	

    

}
