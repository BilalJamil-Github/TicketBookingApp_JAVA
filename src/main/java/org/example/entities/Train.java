package org.example.entities;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;


@JsonIgnoreProperties(ignoreUnknown = true)
public class Train {
    private String trainId;
    private String trainNo;
    private List<List<Integer>> seats;
    private Map<String, String> stationsTime;
    private List<String> stations;

    public Train(String trainId, String trainNo, List<List<Integer>> seats,
                 Map<String, String> stationsTime, List<String> stations) {
        this.trainId = trainId;
        this.trainNo = trainNo;
        this.seats = seats;
        this.stationsTime = stationsTime;
        this.stations = stations;
    }

    public Train() {
    }


    public String getTrainId() {
        return trainId;
    }
    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public String getTrainNo() {
        return trainNo;
    }
    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public List<List<Integer>> getSeats() {
        return seats;
    }
    public void setSeats(List<List<Integer>> seats) {
        this.seats = seats;
    }

    public Map<String, String> getStationsTime() {
        return stationsTime;
    }
    public void setStationsTime(Map<String, String> stationsTime) {
        this.stationsTime = stationsTime;
    }

    public List<String> getStations() {
        return stations;
    }
    public void setStations(List<String> stations) {
        this.stations = stations;
    }



    public String getTrainInfo() {
        return "Train ID: " + trainId +
                ", Train No: " + trainNo +
                ", Stations: " + stations +
                ", Stations Time: " + stationsTime +
                ", Seats: " + seats;
    }
}
