package seats;

import java.util.UUID;

public class Seat {
    private String seatNumber;
    private SeatStatus status;
    private SeatType type;

    public Seat(SeatType type){
        this.seatNumber = UUID.randomUUID().toString();
        this.type = type;
        this.status = SeatStatus.AVAILABLE;
    }

    public String getSeatNumber(){
        return seatNumber;
    }

    public SeatStatus getStatus(){
        return status;
    }

    public SeatType getType(){
        return type;
    }

    public void reserve(){
        status = SeatStatus.RESERVED;
    }

    public void release(){
        status = SeatStatus.AVAILABLE;
    }

    public synchronized boolean isBooked(){
        return !status.equals(SeatStatus.AVAILABLE);
    }
}
