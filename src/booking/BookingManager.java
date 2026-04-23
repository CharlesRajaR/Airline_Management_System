
package booking;

import java.util.HashMap;
import java.util.Map;

import Passenger.Passenger;
import flights.Flight;
import seats.Seat;

public class BookingManager {
    private static BookingManager instance;
    private final Map<String, Booking> bookings;
    private final Object lock = new Object();

    private BookingManager(){
        bookings = new HashMap<>();
    }

    public static synchronized BookingManager getInstance(){
        if(instance == null){
            instance = new BookingManager();
        }

        return instance;
    }


    public Booking createBooking(Flight flight, Seat seat, Passenger passenger, double price){
        Booking booking = new Booking(flight, seat, passenger, price);

        synchronized(lock){
            bookings.put(booking.getId(), booking);
        }

        return booking;
    }


    public void cancelBooking(String bookingNo){
        
        synchronized(lock){
            Booking booking = bookings.get(bookingNo);
            booking.cancelBooking();
        }

    }


}
