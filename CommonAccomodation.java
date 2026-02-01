package spckMinhJSA13;
import java.util.ArrayList;

public class CommonAccomodation extends Accommodation {
    private ArrayList<Room> rooms;
    private float accommodationRating;

    public CommonAccomodation(int id, String name, String address, String city, ArrayList<Room> rooms, float accommodationRating) {
        super(id, name, address, city);
        this.accommodationRating = accommodationRating;
        this.rooms = rooms;
    }

    public CommonAccomodation(int id, String name, String address, String city, float accommodationRating) {
        super(id, name, address, city);
        this.accommodationRating = accommodationRating;
    }
    
    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public float getAccommodationRating() {
        return accommodationRating;
    }

    // @Override
    // public String toString() {
    //     return "CommonAccomodation[" +
    //             "rooms=" + rooms +
    //             ", accommodationRating=" + accommodationRating +
    //             ", name='" + name + '\'' +
    //             ", address='" + address + '\'' +
    //             ", city=" + city +
    //             ']';
    // }

}