package flights;

import java.util.UUID;

public class Aircraft {
    private String id;
    private String model;
    private int totalSeats;

    public Aircraft(String model, int totalSeats){
        this.id = UUID.randomUUID().toString();
        this.model = model;
        this.totalSeats = totalSeats;
    }

    public String getId(){
        return id;
    }

    public String getModel(){
        return model;
    }

    public int getTotalSeats(){
        return totalSeats;
    }
}

