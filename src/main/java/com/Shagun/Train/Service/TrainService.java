package com.Shagun.Train.Service;


import com.Shagun.Train.Entity.Train;
import com.Shagun.Train.Repositry.TrainRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainService {

    private TrainRepository trainRepository;

    public TrainService(TrainRepository trainRepository)
    {
        this.trainRepository=trainRepository;
    }

    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }

    public Train addTrain(Train train)
    {
        return trainRepository.save(train);
    }

}
