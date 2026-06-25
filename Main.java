import java.util.*;
import model.*;
import service.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        FlightService flightService = new FlightService();
        BookingService bookingService = new BookingService();

        User user = new User(1, "Tejas");

        while (true) {

            System.out.println("\n===== FLIGHT BOOKING SYSTEM =====");
            System.out.println("1. View Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Available Flights ---");
                    for (Flight f : flightService.getAllFlights()) {
                        System.out.println(
                                f.getId() + " " +
                                f.getFlightNumber() + " " +
                                f.getSource() + "->" +
                                f.getDestination() +
                                " Seats: " + f.getAvailableSeats() +
                                " Price: " + f.getPrice()
                        );
                    }
                    break;

                case 2:
                    System.out.print("Enter Flight ID (1-10): ");
                    int id = sc.nextInt();

                    Flight flight = flightService.findFlight(id);

                    if (flight == null) {
                        System.out.println(" Invalid flight ID");
                        break;
                    }

                    System.out.print("Enter seats: ");
                    int seats = sc.nextInt();

                    if (seats <= 0) {
                        System.out.println(" Invalid seat count");
                        break;
                    }

                    Booking booking = bookingService.createBooking(1, user, flight, seats);

                    if (booking != null) {
                        System.out.println("Booking successful!");
                    } else {
                        System.out.println(" Booking failed! Not enough seats.");
                    }
                    break;

                case 3:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println(" Invalid choice! Try again.");
            }
        }
    }
}