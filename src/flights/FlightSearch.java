package flights;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FlightSearch {
    private List<Flight> flights;

    public FlightSearch(){
        this.flights = new ArrayList<>();
    }

    public void addFlight(Flight flight){
        flights.add(flight);
    }

    public List<Flight> searchFlights(String source, String destination, String departureTime){
        List<Flight> flights1 = flights.stream()
        .filter((flight) -> flight.getSource().equalsIgnoreCase(source) && flight.getDestination().equalsIgnoreCase(destination) && flight.getDeparture().toString().equalsIgnoreCase(departureTime.toString()))
        .collect(Collectors.toList());

        return flights1;
    }
    
}
