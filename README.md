# Airline Management System

A comprehensive Java-based airline management system simulation that handles flights, passenger bookings, seat management, and payment processing.

## Overview

This project demonstrates a full-featured airline operations platform built with Java, following object-oriented principles and design patterns. The system enables airlines to manage aircraft, schedule flights, handle passenger bookings, and process payments in a streamlined manner.

## Features

### ✈️ Flight Management
- **Aircraft Registration**: Add and manage aircraft with configurable total seat capacity
- **Flight Scheduling**: Create flights with source, destination, departure, and arrival times
- **Flight Search**: Search for available flights by route and date
- **Flight Status Tracking**: Monitor flight status (ON_TIME, DELAYED, CANCELLED)

### 👥 Passenger Management
- **Passenger Registration**: Add passengers with name and email
- **Unique ID Generation**: Auto-generated UUID for each passenger
- **Passenger Records**: Store and retrieve passenger information

### 🎫 Booking System
- **Flight Booking**: Reserve seats on flights for passengers
- **Booking Management**: Create, track, and cancel bookings
- **Thread-Safe Operations**: Synchronized booking management to prevent race conditions
- **Booking Status**: Track booking lifecycle (CONFIRMED, CANCELLED)

### 💺 Seat Management
- **Seat Types**: Support for different seat classes (ECONOMY, BUSINESS, FIRST_CLASS)
- **Seat Availability**: Track seat status (AVAILABLE, RESERVED, BOOKED)
- **Seat Reservation**: Reserve and release seats as needed
- **Seat Tracking**: Monitor individual seat assignments

### 💳 Payment Processing
- **Multiple Payment Methods**: Support for CARD, NET_BANKING, and UPI payments
- **Payment Processing**: Process payments with various methods
- **Payment Status**: Track payment lifecycle (PENDING, COMPLETED, FAILED)
- **Transaction Management**: Manage payment records and amounts

## Project Structure

```
src/
├── App.java                          # Main application entry point
├── AirlineManager.java               # Core manager using Singleton pattern
├── Passenger/
│   └── Passenger.java               # Passenger entity
├── flights/
│   ├── Aircraft.java                # Aircraft model
│   ├── Flight.java                  # Flight entity
│   ├── FlightSearch.java            # Flight search functionality
│   └── FlightStatus.java            # Flight status enum
├── booking/
│   ├── Booking.java                 # Booking entity
│   ├── BookingManager.java          # Booking management (Singleton pattern)
│   └── BookingStatus.java           # Booking status enum
├── payment/
│   ├── Payment.java                 # Payment entity
│   ├── PaymentProcessor.java        # Payment processing (Singleton pattern)
│   ├── PaymentMethod.java           # Payment method enum
│   └── PaymentStatus.java           # Payment status enum
└── seats/
    ├── Seat.java                    # Seat entity
    ├── SeatType.java                # Seat type enum (ECONOMY, BUSINESS, FIRST_CLASS)
    └── SeatStatus.java              # Seat status enum
```

## Architecture & Design Patterns

### Singleton Pattern
The system uses the Singleton pattern for critical manager classes:
- **AirlineManager**: Central hub for all airline operations
- **BookingManager**: Manages all booking operations
- **PaymentProcessor**: Handles all payment transactions

This ensures a single point of control and consistency across the application.

### Thread Safety
- **Synchronized Methods**: Critical sections use synchronization to prevent race conditions
- **Lock Objects**: BookingManager uses explicit locks for thread-safe operations
- **Concurrent Booking**: Multiple threads can safely book seats simultaneously

### Object-Oriented Design
- **Encapsulation**: Data hiding with private fields and public accessors
- **Composition**: Entities composed of related objects (Flight contains Aircraft and Seats)
- **Enumerations**: Status and type information managed through enums

## Key Classes

### AirlineManager
Central facade managing all system operations:
- Add aircraft and flights
- Register passengers
- Book flights and process payments
- Search flights by route and date
- Cancel bookings

### Flight
Represents a scheduled flight with:
- Aircraft assignment
- Route information (source, destination)
- Schedule (departure, arrival times)
- Seat inventory and availability

### Booking
Manages flight reservations with:
- Passenger assignment
- Seat allocation
- Price information
- Status tracking

### Payment
Handles transaction processing with:
- Multiple payment method support
- Amount tracking
- Status management (PENDING, COMPLETED)

## Usage Example

```java
// Initialize the airline manager
AirlineManager airlineManager = AirlineManager.getInstance();

// Add an aircraft
Aircraft aircraft = airlineManager.addAircraft("Airbus A320", 100);

// Create seats for the aircraft
List<Seat> seats = new ArrayList<>();
for(int i = 0; i < aircraft.getTotalSeats(); i++){
    seats.add(new Seat(SeatType.ECONOMY));
}

// Schedule a flight
LocalDateTime departure = LocalDateTime.of(2026, 4, 22, 17, 30);
LocalDateTime arrival = LocalDateTime.of(2026, 4, 22, 15, 30);
Flight flight = airlineManager.addFlight("India", "USA", departure, arrival, 
                                         aircraft.getId(), seats);

// Register a passenger
Passenger passenger = airlineManager.addPassenger("John Doe", "john@example.com");

// Book a flight
Booking booking = airlineManager.bookFlight(flight.getId(), passenger.getId(), 
                                            seats.get(0), 10000);
```

## Technologies & Dependencies

- **Language**: Java
- **Build Environment**: VS Code with Java Extensions
- **Key Libraries**:
  - `java.time.LocalDateTime`: Schedule management
  - `java.util`: Collections (HashMap, ArrayList, List)
  - `java.util.UUID`: Unique identifier generation

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- VS Code with Java Extension Pack (or any Java IDE)

### Setup Instructions

1. **Clone the repository**
   ```bash
   git clone https://github.com/CharlesRajaR/Airline_Management_System.git
   cd Airline_Management_System
   ```

2. **Build the project**
   ```bash
   javac -d bin src/*.java src/**/*.java
   ```

3. **Run the application**
   ```bash
   java -cp bin App
   ```

### VS Code Configuration
The project is pre-configured for VS Code with Java support. Ensure you have:
- Extension Pack for Java installed
- Java Language Support extension enabled
- Debugger for Java extension for debugging support

## How to Use

1. **Start the application**: Run `App.java`
2. **Register aircraft**: Add aircraft with seating capacity
3. **Create flights**: Schedule flights with routes and times
4. **Register passengers**: Add passenger information
5. **Book flights**: Reserve seats for passengers
6. **Process payments**: Complete booking with payment

## Current Features Demonstrated

The demo in `App.java` showcases:
- Creating an aircraft with 100 seats
- Scheduling a flight from India to USA
- Registering 100 passengers
- Booking all available seats with payment processing
- Automatic payment method selection (CARD)

## Future Enhancements

Potential improvements for the system:
- [ ] Database integration (MySQL, PostgreSQL)
- [ ] REST API endpoints (Spring Boot)
- [ ] Web-based user interface
- [ ] Email notifications for bookings
- [ ] Cancellation and refund management
- [ ] Dynamic pricing system
- [ ] Loyalty rewards program
- [ ] Advanced seat selection UI
- [ ] Baggage management system
- [ ] Check-in and boarding process
- [ ] User authentication and authorization
- [ ] Analytics and reporting

## Thread Safety Notes

The system implements thread-safe operations for concurrent access:
- **BookingManager**: Uses synchronized methods and lock objects
- **Seat Management**: Atomic operations on seat status
- **Payment Processing**: Thread-safe payment state transitions

This allows multiple users to safely book flights simultaneously without data corruption.

## Folder Structure

- `src/`: Source code for all Java classes
- `bin/`: Compiled output directory
- `.vscode/`: VS Code workspace configuration
- `README.md`: This file

## License

This project is provided as-is for educational purposes.

## Author

Charles Raja R

---

**Project Status**: Active Development  
**Last Updated**: April 23, 2026