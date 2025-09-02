package org.example.services;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TrainService {
       private List<Train> trainList;
       private ObjectMapper objectMapper = new ObjectMapper();
       private static final String TRAIN_PATH = "C:/Users/Hp/Desktop/TicketBooking/src/main/java/org/example/localDB/trains.json";

       public TrainService() throws IOException {
             File trains = new File(TRAIN_PATH);
             trainList = objectMapper.readValue(trains, new TypeReference<List<Train>>() {});
       }

       public Optional<Train> getTrainById(String trainId){
          return trainList.stream().filter((t) -> t.getTrainId().equals(trainId)).findFirst();
       }

       public Optional<Train> getTrainByNo(String trainId){
           return trainList.stream().filter((t) -> t.getTrainId().equals(trainId)).findFirst();
       }

       public List<Train> getAllTrains(){
            return trainList;
       }

      public Boolean saveTrainListToFile() throws IOException{
          File trainsFile = new File(TRAIN_PATH);
          objectMapper.writeValue(trainsFile , trainList);
          return true;
      }

    public Boolean reserveSeat(String trainId , int row , int col) throws IOException {
             Optional<Train> trainOpt = getTrainById(trainId);
             if(trainOpt.isPresent()){
                Train train = trainOpt.get();
                List<List<Integer>> seats = train.getSeats();
                if(seats.get(row).get(col) == 0){
                     seats.get(row).set(col , 1);
                     saveTrainListToFile();
                     return true;
                }

             }
             return false;
      }
}
