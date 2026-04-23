import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Passenger.Passenger;
import booking.Booking;
import booking.BookingManager;
import flights.Aircraft;
import flights.Flight;
import flights.FlightSearch;
import payment.Payment;
import payment.PaymentMethod;
import payment.PaymentProcessor;
import seats.Seat;

public class AirlineManager {

    private static AirlineManager instance; 

    private Map<String, Passenger> passengers;
    private Map<String, Flight> flights;
    private BookingManager bookingManager;
    private PaymentProcessor paymentProcessor;
    private Map<String, Aircraft> aircrafts;
    private FlightSearch flightSearch;
    // private BufferedReader br;

    private AirlineManager(){
        this.passengers = new HashMap<>();
        this.flights = new HashMap<>();
        this.bookingManager = BookingManager.getInstance();
        this.paymentProcessor = PaymentProcessor.getInstance();
        this.aircrafts = new HashMap<>();
        this.flightSearch = new FlightSearch();
        // br = new BufferedReader(new InputStreamReader(System.in));
    }

    public static AirlineManager getInstance(){
        if(instance == null){
            instance = new AirlineManager();
        }

        return instance;
    }

    public Passenger addPassenger(String name, String email) {
        System.out.println("Passenger adding to database: \nName: "+name+"\nEmail: "+email+"\n");
        Passenger passenger = new Passenger(name, email);
        passengers.put(passenger.getId(), passenger);
        System.out.println("passenger added successfully\nId: "+passenger.getId() +"\n");
        return passenger;
    }

    public Aircraft addAircraft(String model, int totalSeats) {
        System.out.println("Adding Aircraft...\nModel: "+model+"\n Total Seats: "+totalSeats+"\n");
        Aircraft aircraft = new Aircraft(model, totalSeats);
        aircrafts.put(aircraft.getId(), aircraft);
        System.out.println("Aircraft added successfully");
        return aircraft;
    }

    public Flight addFlight(String source, String destination, LocalDateTime departure,
                            LocalDateTime arrival, String aircraftNumber, List<Seat> availableSeats) {
        Aircraft aircraft = aircrafts.get(aircraftNumber);
        System.out.println("Adding New Flight...");
        Flight flight = new Flight(aircraft, source, destination, arrival, departure, availableSeats);
        System.out.println("Flight created successfully!\nAircraft Model: "+aircraft.getModel()+"\nSource: "+flight.getSource()+"\nDestination: "+flight.getDestination()+        "\nArrival Time: "+flight.getArrival().toString()+ "\n Departure Time: "+flight.getDeparture().toString() 
        +"\n Total Available Seats: "+flight.getAircraft().getTotalSeats());
        
        flights.put(flight.getId(), flight);
        flightSearch.addFlight(flight);
        return flight;
    }

    public List<Flight> searchFlights(String source, String destination, LocalDateTime date) {
        return flightSearch.searchFlights(source, destination, date.toString());
    }

    public Booking bookFlight(String flightNumber, String passengerId, Seat seat, double price) throws NumberFormatException, IOException {
        System.out.println("Booking Flight...\n");
        
        Flight flight = flights.get(flightNumber);
        Passenger passenger = passengers.get(passengerId);
        System.out.println("For: "+passenger.getName()+"\nPassenger Id: "+passenger.getId());
        System.out.println("Flight Information: \nFlight Arrival: "+flight.getArrival().toString()+"\nFlight Departure: "+ flight.getDeparture().toString() + "\nSource: "+flight.getSource()+ "\nDestination: "+flight.getDestination());
        Booking booking = bookingManager.createBooking(flight, seat, passenger, price);

        // System.out.println("Flight Booked Successfully!");
        
        // System.out.println("Enter the payment method: \n1.CARD\n2.NET BANKING\n3.UPI\n");
        // int option = Integer.parseInt(br.readLine());

        int option = 1;
        PaymentMethod method = option == 1 ? PaymentMethod.CARD : option == 2 ? PaymentMethod.NET_BANKING : PaymentMethod.UPI;
        System.out.println("Processing Payment...");
        Payment payment = new Payment(booking.getPrice(), method);
        paymentProcessor.processPayment(payment);
        System.out.println("Payment Successful!");
        System.out.println("Flight Booked Successfully!");
        return booking;
    }

    public void cancelBooking(String bookingNumber) {
        bookingManager.cancelBooking(bookingNumber);
    }

    public void processPayment(Payment payment) {
        paymentProcessor.processPayment(payment);
    }

}
