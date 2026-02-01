package spckMinhJSA13;
public class LuxuryAccomodation extends Accommodation {
    private boolean hasPrivatePool;
    private boolean hasBavarageService;
    private boolean hasBreakfastFree;
    private boolean hasFitnessCenter;
    private int maxiumPersons;
    private int costPerNight;

    public LuxuryAccomodation(int id, String name, String address, String city) {
        super(id, name, address, city);
    }

    public LuxuryAccomodation(int id, String name, String address, String city, boolean hasPrivatePool,
                              boolean hasBavarageService, boolean hasBreakfastFree, boolean hasFitnessCenter,
                              int maxiumPersons, int costPerNight) {
        super(id, name, address, city);
        this.hasPrivatePool = hasPrivatePool;
        this.hasBavarageService = hasBavarageService;
        this.hasBreakfastFree = hasBreakfastFree;
        this.hasFitnessCenter = hasFitnessCenter;
        this.maxiumPersons = maxiumPersons;
        this.costPerNight = costPerNight;
    }

    public void setHasPrivatePool(boolean hasPrivatePool) {
        this.hasPrivatePool = hasPrivatePool;
    }
    public void setHasBavarageService(boolean hasBavarageService) {
        this.hasBavarageService = hasBavarageService;
    }
    public void setHasBreakfastFree(boolean hasBreakfastFree) {
        this.hasBreakfastFree = hasBreakfastFree;
    }
    public void setHasFitnessCenter(boolean hasFitnessCenter) {
        this.hasFitnessCenter = hasFitnessCenter;
    }
    public void setMaxiumPersons(int maxiumPersons) {
        this.maxiumPersons = maxiumPersons;
    }
    public void setCostPerNight(int costPerNight) {
        this.costPerNight = costPerNight;
    }

    public boolean hasPrivatePool() {
        return hasPrivatePool;
    }
    public boolean hasBavarageService() {
        return hasBavarageService;
    }
    public boolean hasBreakfastFree() {
        return hasBreakfastFree;
    }
    public boolean hasFitnessCenter() {
        return hasFitnessCenter;
    }
    public int getMaxiumPersons() {
        return maxiumPersons;
    }
    public int getCostPerNight() {
        return costPerNight;
    }

    
}