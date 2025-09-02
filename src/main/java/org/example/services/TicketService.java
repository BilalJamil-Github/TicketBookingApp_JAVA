package org.example.services;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Ticket;
import org.example.entities.User;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class TicketService {
    private List<Ticket> ticketsList;
    private ObjectMapper objectMapper = new ObjectMapper();
    private static final String TICKET_PATH = "C:/Users/Hp/Desktop/TicketBooking/src/main/java/org/example/localDB/tickets.json";
    private User user;

    public TicketService(User user) throws IOException {
        this.user = user;
        File Tickets = new File(TICKET_PATH);
        ticketsList = objectMapper.readValue(Tickets, new TypeReference<List<Ticket>>() {
        });
    }


    public boolean createTicket(Ticket ticket) throws IOException {
        boolean added = ticketsList.add(ticket);
        if (added) saveTicketListToFile();
        return added;
    }

    public Optional<Ticket> getTicket(String ticketId){
        return ticketsList.stream().filter((ticket) -> ticket.getTicketId().equals(ticketId)).findFirst();
    }

    public List<Ticket> getAllTickets(){
        return ticketsList;
    }

    public Boolean saveTicketListToFile() throws IOException{
        File ticketsFile = new File(TICKET_PATH);
        objectMapper.writeValue(ticketsFile , ticketsList);
        return true;
    }

}
