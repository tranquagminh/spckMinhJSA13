package spckMinhJSA13;
import java.util.ArrayList;

public class Homestay extends CommonAccomodation {

    public Homestay(int id, String name, String address, String city, ArrayList<Room> rooms, float accommodationRating) {
        super(id, name, address, city, rooms, accommodationRating);
    }
    
    public Homestay(int id, String name, String address, String city, float accommodationRating) {
        super(id, name, address, city, accommodationRating);
    }

    @Override
    public String toString() {
        return "Homestay[" + id +
                ", " + name +
                ", " + address +
                ", " + getAccommodationRating() +
                ", " + city +
                ']';
    }

    
}