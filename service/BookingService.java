package service;

import model.*;

public class BookingService {
    private PaymentService paymentService = new PaymentService();

    public Booking createBooking(int id, User user, Flight flight, int seats) {
        if (flight.getAvailableSeats() < seats) {
            System.out.println("Not enough seats!");
            return null;
        }

        double total = seats * flight.getPrice();

        if (paymentService.processPayment(total)) {
            for (int i = 0; i < seats; i++)
                flight.bookSeat();

            return new Booking(id, user, flight, seats);
        }

        return null;
    }
}