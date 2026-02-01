package spckMinhJSA13;
public class CruiseShip extends LuxuryAccomodation {
    private boolean hasBarPrivate;

    public CruiseShip(int id, String name, String address, String city, boolean hasPrivatePool,
            boolean hasBavarageService, boolean hasBreakfastFree, boolean hasFitnessCenter,
            int maxiumPersons, int costPerNight, boolean hasBarPrivate) {
        super(id, name, address, city, hasPrivatePool, hasBavarageService, hasBreakfastFree,
                hasFitnessCenter, maxiumPersons, costPerNight);
        this.hasBarPrivate = hasBarPrivate;
    }

    public boolean hasBarPrivate() {
        return hasBarPrivate;
    }

    public void setHasBarPrivate(boolean hasBarPrivate) {
        this.hasBarPrivate = hasBarPrivate;
    }

    @Override
    public String toString() {
        return "CruiseShip[" + id +
                ", " + name +
                ", " + address +
                ", " + city +
                ", " + hasBarPrivate +
                ", " + hasPrivatePool() +
                ", " + hasBavarageService() +
                ", " + hasBreakfastFree() +
                ", " + hasFitnessCenter() +
                ']';
    }
}