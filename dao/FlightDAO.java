package dao;

import model.Flight;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {

    private List<Flight> flights = new ArrayList<>();

    public FlightDAO() {

        flights.add(new Flight(1, "AI101", "Delhi", "Mumbai", 5000, 100));
        flights.add(new Flight(2, "AI102", "Delhi", "Mumbai", 4500, 80));
        flights.add(new Flight(3, "AI103", "Mumbai", "Goa", 3000, 60));
        flights.add(new Flight(4, "AI104", "Bangalore", "Delhi", 7000, 90));
        flights.add(new Flight(5, "AI105", "Chennai", "Kolkata", 6500, 70));
        flights.add(new Flight(6, "AI106", "Pune", "Hyderabad", 4000, 85));
        flights.add(new Flight(7, "AI107", "Ahmedabad", "Mumbai", 2500, 120));
        flights.add(new Flight(8, "AI108", "Delhi", "Jaipur", 2000, 150));
        flights.add(new Flight(9, "AI109", "Kolkata", "Bangalore", 8000, 55));
        flights.add(new Flight(10, "AI110", "Goa", "Delhi", 7500, 65));
    }

    // Get all flights
    public List<Flight> getAllFlights() {
        return flights;
    }

    // Find flight by ID
    public Flight getFlightById(int id) {
        for (Flight f : flights) {
            if (f.getId() == id) {
                return f;
            }
        }
        return null;
    }

    // Optional: Find by flight number (useful upgrade)
    public Flight getFlightByNumber(String flightNumber) {
        for (Flight f : flights) {
            if (f.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return f;
            }
        }
        return null;
    }
}