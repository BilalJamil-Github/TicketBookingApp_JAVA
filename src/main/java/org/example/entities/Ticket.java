package org.example.entities;

public class Ticket {
    private String ticketId;
    private String userId;
    private String source;
    private String destination;
    private String dateOfTravel;
    private Train train;
    private int price;
    private int seatRow;
    private int seatCol;

    public Ticket() {}

    public Ticket(String ticketId, Integer seatCol , Integer seatRow , Integer price ,
                  String userId , String source , String destination ,
                  String dateOfTravel , Train train) {
        this.ticketId = ticketId;
        this.userId = userId;
        this.source = source;
        this.destination = destination;
        this.dateOfTravel = dateOfTravel;
        this.train = train;
        this.price = price;
        this.seatCol = seatCol;
        this.seatRow = seatRow;
    }

    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getDateOfTravel() { return dateOfTravel; }
    public void setDateOfTravel(String dateOfTravel) { this.dateOfTravel = dateOfTravel; }

    public Train getTrain() { return train; }
    public void setTrain(Train train) { this.train = train; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public int getSeatRow() { return seatRow; }
    public void setSeatRow(int seatRow) { this.seatRow = seatRow; }

    public int getSeatCol() { return seatCol; }
    public void setSeatCol(int seatCol) { this.seatCol = seatCol; }

    @Override
    public String toString() {
        return "Ticket : {" +
                " ticketId : " + this.ticketId +
                " UserId : " + this.userId +
                " Source : " + this.source +
                " Destination : " + this.destination +
                " Date of Travel : " + this.dateOfTravel +
                " TrainId : " + (this.train != null ? this.train.getTrainId() : "N/A") +
                " Price : " + this.price +
                " Seat : [ " + this.seatRow + " ] - [ " + this.seatCol + " ] " +
                "}";
    }
}
