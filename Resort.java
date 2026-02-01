package spckMinhJSA13;
import java.util.ArrayList;

public class Resort extends CommonAccomodation {

    private int starRating;
    private boolean hasPrivatePool;

    public Resort(int id, String name, String address, String city, ArrayList<Room> rooms, float accommodationRating,
            int starRating, boolean hasPrivatePool) {
        super(id, name, address, city, rooms, accommodationRating);
        this.starRating = starRating;
        this.hasPrivatePool = hasPrivatePool;
    }

    public Resort(int id, String name, String address, String city, float accommodationRating, int starRating,
            boolean hasPrivatePool) {
        super(id, name, address, city, accommodationRating);
        this.starRating = starRating;
        this.hasPrivatePool = hasPrivatePool;
    }

    public void setStarRating(int starRating) {
        this.starRating = starRating;
    }

    public void setHasPrivatePool(boolean hasPrivatePool) {
        this.hasPrivatePool = hasPrivatePool;
    }

    public int getStarRating() {
        return starRating;
    }

    public boolean hasPrivatePool() {
        return hasPrivatePool;
    }

    @Override
    public String toString() {
        return "Resort[" + id +
                ", " + name +
                ", " + starRating +
                ", " + address +
                ", " + hasPrivatePool +
                ", " + city +
                ']';
    }

}