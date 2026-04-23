package flights;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import seats.Seat;

public class Flight {
    private String id;
    private Aircraft aircraft;
    private Map<String, Seat> seats;
    private String source;
    private String destination;
    private LocalDateTime arrival;
    private LocalDateTime departure;
    private List<Seat> availableSeats;
    private FlightStatus status;

    public Flight(Aircraft aircraft, String source, String destination, LocalDateTime arrival, 
        LocalDateTime departure, List<Seat> availableSeats
    ){
        this.id = UUID.randomUUID().toString();
        this.aircraft = aircraft;
        this.seats = new HashMap<>();
        this.source = source;
        this.destination = destination;
        this.arrival = arrival;
        this.departure = departure;
        this.availableSeats = availableSeats;
        this.status = FlightStatus.ON_TIME;
    }

    public Aircraft getAircraft(){
        return aircraft;
    }

    public boolean isBooked(String seatNo){
        Seat seat = seats.get(seatNo);
        if(seat.isBooked()){
            return true;
        }

        return false;
    }

    public void reserveSeat(String seatNo){
        Seat seat = seats.get(seatNo);
        if(seat == null){
            System.out.println("Seat with no: "+seatNo+ " is not available");
        }

        seat.reserve();
    }

    public void cancelSeat(String seatNo){
        Seat seat = seats.get(seatNo);
        if(seat == null){
            System.out.println("Seat with no: "+seatNo+ " is not available");
        }

        seat.release();
    }

    
    public String getId(){
        return id;
    }

    public String getSource(){
        return source;
    }

    public String getDestination(){
        return destination;
    }

    public LocalDateTime getArrival(){
        return arrival;
    }

    public LocalDateTime getDeparture(){
        return departure;
    }

    public FlightStatus getStatus(){
        return status;
    }

    public List<Seat> getAvailableSeats(){
        return availableSeats;
    }
    
}
