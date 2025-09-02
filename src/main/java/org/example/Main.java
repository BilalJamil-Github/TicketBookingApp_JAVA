package org.example;

import org.example.entities.User;
import org.example.services.UserBookingService;
import org.example.services.TrainService;
import org.example.services.TicketService;
import org.example.entities.Train;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.example.entities.Ticket;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Train selectedTrain;
        try {
             User newUser = new User("Bilal", "mypassword", null, null, "U1");
             UserBookingService userBookingService = new UserBookingService(newUser);
             Boolean user = userBookingService.signUp(newUser);
             if(user){
               Boolean login = userBookingService.loginUser();
               if(login){
                   TrainService trainService = new TrainService();
                   TicketService ticketService = new TicketService(newUser);

                   List<Train> trains = trainService.getAllTrains();
                   System.out.println("🚂 Available Trains:      Train Id :           Train No: ");
                   trains.forEach(t -> System.out.println(" - " + t.getTrainId() + " : " + t.getTrainNo()));
                    System.out.println("Enter Train Id : ");
                    String searchedTrain = scanner.next();
                    Optional<Train> train =  trainService.getTrainById(searchedTrain);
                     if(train.isPresent()){
                         selectedTrain = train.get();
                         System.out.println("Train Found: " + selectedTrain.getTrainNo() + " (" + selectedTrain.getTrainId() + ")");
                         System.out.println("Stations: " + selectedTrain.getStations());

                         System.out.println("Do you want to book the ticket ,Enter Y or N");
                         String ticketEnsurity = scanner.next();
                         if(ticketEnsurity.equals("Y") || ticketEnsurity.equals("y")){
                             String ticketId = "T - " +  (Math.random() * 1000);

                             System.out.println(selectedTrain.getSeats());
                             System.out.println("Enter Row");
                             Integer seatrow = scanner.nextInt();
                             System.out.println("Enter Column");
                             Integer seatcol = scanner.nextInt();
                             trainService.reserveSeat(selectedTrain.getTrainId() , seatrow, seatcol);
                             int price = 2000;
                             System.out.println("Select Stations");
                             System.out.println("Stations: " + selectedTrain.getStations());
                             System.out.println("Select Source Station : ");
                             String source = scanner.next();
                             System.out.println("Select Destination Station : ");
                             String destination = scanner.next();
                             System.out.println("Enter Date of Travel (dd-mm-yyyy) : ");
                             String dateOfTravel = scanner.next();

                             Ticket newTicket = new Ticket(
                                    ticketId,
                                     seatcol,
                                     seatrow,
                                     price,
                                     newUser.getUserId(),
                                     source,
                                     destination,
                                     dateOfTravel,
                                     selectedTrain
                             );

                           Boolean ticketBooked = ticketService.createTicket(newTicket);
                           if(ticketBooked){
                               System.out.println("Ticket Booked : Check the database");
                           }

                         } else if(ticketEnsurity.equals("N") || ticketEnsurity.equals("n")){
                             System.out.println("Thanks for coming");
                         }
                         else{
                             System.out.println("Wrong inputs");
                         }

                     }

               }
             }
         } catch (Exception e) {
             throw new RuntimeException(e);
         }
    }
}