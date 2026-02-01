package spckMinhJSA13;
public class Villa extends LuxuryAccomodation {

    public Villa(int id, String name, String address, String city, boolean hasPrivatePool,
            boolean hasBavarageService, boolean hasBreakfastFree, boolean hasFitnessCenter,
            int maxiumPersons, int costPerNight) {
        super(id, name, address, city, hasPrivatePool, hasBavarageService, hasBreakfastFree,
                hasFitnessCenter, maxiumPersons, costPerNight);
    }

    @Override
    public String toString() {
        return "Villa[" + id +
                ", " + name +
                ", " + address +
                ", " + city +
                ", " + hasPrivatePool() +
                ", " + hasBavarageService() +
                ", " + hasBreakfastFree() +
                ", " + hasFitnessCenter() +
                ", " + getMaxiumPersons() +
                ", " + getCostPerNight() +
                ']';
    }
}