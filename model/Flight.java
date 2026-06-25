package model;

public class Flight {
    private int id;
    private String flightNumber;
    private String source;
    private String destination;
    private double price;
    private int availableSeats;

    public Flight(int id, String flightNumber, String source, String destination, double price, int availableSeats) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.price = price;
        this.availableSeats = availableSeats;
    }

    public int getId() { return id; }
    public String getFlightNumber() { return flightNumber; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
    public int getAvailableSeats() { return availableSeats; }

    public void bookSeat() {
        if (availableSeats > 0)
            availableSeats--;
    }
}