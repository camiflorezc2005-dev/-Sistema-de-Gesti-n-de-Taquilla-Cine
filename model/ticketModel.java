package model;

public class ticketModel {

    private int ticketId;
    private String ticketDate;
    private String ticketStatus;
    private String ticketMovie;
    private double ticketTotalValue;

    public ticketModel(){}

    public ticketModel(String ticketDate, String ticketStatus, String ticketMovie, double ticketTotalValue){
        this.ticketDate = ticketDate;
        this.ticketStatus = ticketStatus;
        this.ticketMovie = ticketMovie;
        this.ticketTotalValue = ticketTotalValue;
    }

    public int getTicketId() { return ticketId; }
    public void setTicketId(int ticketId) { this.ticketId = ticketId; }

    public String getTicketDate() { return ticketDate; }
    public void setTicketDate(String ticketDate) { this.ticketDate = ticketDate; }

    public String getTicketStatus() { return ticketStatus; }
    public void setTicketStatus(String ticketStatus) { this.ticketStatus = ticketStatus; }

    public String getTicketMovie() { return ticketMovie; }
    public void setTicketMovie(String ticketMovie) { this.ticketMovie = ticketMovie; }

    public double getTicketTotalValue() { return ticketTotalValue; }
    public void setTicketTotalValue(double ticketTotalValue) { this.ticketTotalValue = ticketTotalValue; }
}