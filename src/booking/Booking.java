
package booking;

import java.util.UUID;

import Passenger.Passenger;
import flights.Flight;
import seats.Seat;

public class Booking { 
    private String id;
    private Flight flight;
    private Seat seat;
    private Passenger passenger;
    private double price;
    private BookingStatus status;

    Booking(Flight flight, Seat seat, Passenger passenger, double price){
        this.id = UUID.randomUUID().toString();
        this.seat = seat;
        this.passenger = passenger;
        this.flight = flight;
        this.price = price;
    }

    public BookingStatus getBookingStatus(){
        return status;
    }
    public double getPrice(){
        return price;
    }

    public String getId(){
        return id;
    }

    public Flight getFlight(){
        return flight;
    }

    public Seat getSeat(){
        return seat;
    }

    public Passenger getPassenger(){
        return passenger;
    }

    public void cancelBooking(){
        status = BookingStatus.CANCELLED;
    }
}
