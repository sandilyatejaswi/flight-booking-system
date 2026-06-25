package model;

public class Booking {
    private int bookingId;
    private User user;
    private Flight flight;
    private int seatsBooked;

    public Booking(int bookingId, User user, Flight flight, int seatsBooked) {
        this.bookingId = bookingId;
        this.user = user;
        this.flight = flight;
        this.seatsBooked = seatsBooked;
    }

    public double getTotalPrice() {
        return seatsBooked * flight.getPrice();
    }
}
