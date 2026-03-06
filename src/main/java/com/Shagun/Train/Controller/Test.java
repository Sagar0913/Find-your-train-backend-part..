package com.Shagun.Train.Controller;


import com.Shagun.Train.Entity.Station;
import com.Shagun.Train.Entity.Train;
import com.Shagun.Train.Entity.TrainSchedule;
import com.Shagun.Train.Repositry.StationRepository;
import com.Shagun.Train.Repositry.TrainRepository;
import com.Shagun.Train.Repositry.TrainScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/test")
public class Test {

    @Autowired
    StationRepository stationRepository;

    @Autowired
    TrainRepository trainRepository;


    @Autowired
    TrainScheduleRepository trainScheduleRepository;

    @GetMapping
    public void test()
    {
        Station delhi=new Station(null,"New Delhi","NDLS");
        Station Mumbai=new Station(null,"Mumbai-central","CST");
        Station Kolkata=new Station(null,"Kolkata","KOA");
        Station Chennai=new Station(null,"Chennai-Central","MASS");
        Station Katra=new Station(null,"Jammu","SVDK");

        stationRepository.saveAll(List.of(delhi,Mumbai,Kolkata,Chennai,Katra));

        Train rajdhani =new Train(null,"Rajdhani Express","12306",null);
        Train Durunto =new Train(null,"Durunto Express","12506",null);
        Train Shatabdi =new Train(null,"Shatabdi Express","13806",null);
        Train Shreeshakati =new Train(null,"ShreeShakati Express","14566",null);

        trainRepository.saveAll(List.of(rajdhani,Durunto,Shatabdi,Shreeshakati));


        TrainSchedule sc1=new TrainSchedule(null,rajdhani,delhi,Mumbai,"06:00","14:00");
        TrainSchedule sc2=new TrainSchedule(null,rajdhani,delhi,Mumbai,"08:00","19:00");
        TrainSchedule sc3=new TrainSchedule(null,Durunto,delhi,Kolkata,"16:00","22:00");
        TrainSchedule sc4=new TrainSchedule(null,Shreeshakati,delhi,Shreeshakati,"06:00","14:00");

        trainScheduleRepository.saveAll(List.of(sc1,sc2,sc3,sc4));

        System.out.println("Data inserted in database........");
    }
}




