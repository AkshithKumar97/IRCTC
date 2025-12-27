package org.irctc.entity;

import java.sql.Time;
import java.util.List;
import java.util.Map;

public class Train {

    private Long trainId;

    private int number;

    private List<List<Integer>> availableSeats;

    private Time departTime;

    private Map<String, Time> stationTime;

    private List<String> stations;

    public Train() {
    }

    public Train(Long trainId, int number, List<List<Integer>> availableSeats, Time departTime, Map<String, Time> stationTime, List<String> stations) {
        this.trainId = trainId;
        this.number = number;
        this.availableSeats = availableSeats;
        this.departTime = departTime;
        this.stationTime = stationTime;
        this.stations = stations;
    }

    public Long getTrainId() {
        return trainId;
    }

    public void setTrainId(Long trainId) {
        this.trainId = trainId;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public List<List<Integer>> getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(List<List<Integer>> availableSeats) {
        this.availableSeats = availableSeats;
    }

    public Time getDepartTime() {
        return departTime;
    }

    public void setDepartTime(Time departTime) {
        this.departTime = departTime;
    }

    public Map<String, Time> getStationTime() {
        return stationTime;
    }

    public void setStationTime(Map<String, Time> stationTime) {
        this.stationTime = stationTime;
    }

    public List<String> getStations() {
        return stations;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }
}
