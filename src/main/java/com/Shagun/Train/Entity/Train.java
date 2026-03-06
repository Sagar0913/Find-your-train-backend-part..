package com.Shagun.Train.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity

public class Train {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String TrainNumber;

    private String TrainName;


    @OneToMany(mappedBy = "train",cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<TrainSchedule> scheduleList;
    private Train()
    {

    }

    public Train(Long id, String trainNumber, String trainName, List<TrainSchedule> scheduleList) {
        this.id = id;
        TrainNumber = trainNumber;
        TrainName = trainName;
        this.scheduleList = scheduleList;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrainNumber() {
        return TrainNumber;
    }

    public void setTrainNumber(String trainNumber) {
        TrainNumber = trainNumber;
    }

    public String getTrainName() {
        return TrainName;
    }

    public void setTrainName(String trainName) {
        TrainName = trainName;
    }

    public List<TrainSchedule> getScheduleList() {
        return scheduleList;
    }

    public void setScheduleList(List<TrainSchedule> scheduleList) {
        this.scheduleList = scheduleList;
    }
}
