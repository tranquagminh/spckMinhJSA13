package spckMinhJSA13;
import java.util.ArrayList;

public class Hotel extends CommonAccomodation {
    private int starRating;

    public Hotel(int id, String name, String address, String city, ArrayList<Room> rooms, float accommodationRating, int starRating) {
        super(id, name, address, city, rooms, accommodationRating);
        this.starRating = starRating;
    }

    public Hotel(int id, String name, String address, String city, float accommodationRating, int starRating) {
        super(id, name, address, city, accommodationRating);
        this.starRating = starRating;
    }

    public void setStarRating(int starRating) {
        this.starRating = starRating;
    }


    public int getStarRating() {
        return starRating;
    }

    @Override
    public String toString() {
        return "Hotel[" + id +
                 ", " + starRating +
                ", " + name + 
                ", " + address + 
                ", " + city +
                ']';
    }

    
}