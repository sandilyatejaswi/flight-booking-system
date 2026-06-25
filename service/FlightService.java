package service;

import dao.FlightDAO;
import model.Flight;
import java.util.List;

public class FlightService {

    private FlightDAO flightDAO = new FlightDAO();

    public List<Flight> getAllFlights() {
        return flightDAO.getAllFlights();
    }

    public Flight findFlight(int id) {
        return flightDAO.getFlightById(id);
    }
}