import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import Passenger.Passenger;
import flights.Aircraft;
import flights.Flight;
import seats.Seat;
import seats.SeatType;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to Airline Management System");

        AirlineManager airlineManager = AirlineManager.getInstance();

        Aircraft aircraft = airlineManager.addAircraft("indigo", 100);
        List<Seat> seats = new ArrayList<>();
        for(int i = 0; i < aircraft.getTotalSeats(); i++){
            seats.add(new Seat(SeatType.ECONOMY));
        }
        LocalDateTime arrival = LocalDateTime.of(2026,4, 22, 15,30);
        LocalDateTime departure = LocalDateTime.of(2026,4, 22, 17,30);;
       

        Flight flight = airlineManager.addFlight("india","usa", departure, arrival, aircraft.getId(), seats);

        for(int i = 0; i < 100; i++){
            Passenger passenger = airlineManager.addPassenger("name_"+i, "email_"+i);
            airlineManager.bookFlight(flight.getId(), passenger.getId(), seats.get(i), 100000);
        }
    }
}
