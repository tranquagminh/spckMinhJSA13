package spckMinhJSA13;
public class Room {
    private int id;
    private String name;
    private int numberOfFloors;
    private String roomType;
    private int numberOfBeds;
    private int maximumOccupancy;
    private double floorArea;
    private double pricePerNight;

    public Room(int id, String name, int numberOfFloors, String roomType, int numberOfBeds, int maximumOccupancy,
            double floorArea, double pricePerNight) {
        this.id = id;
        this.name = name;
        this.numberOfFloors = numberOfFloors;
        this.roomType = roomType;
        this.numberOfBeds = numberOfBeds;
        this.maximumOccupancy = maximumOccupancy;
        this.floorArea = floorArea;
        this.pricePerNight = pricePerNight;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public int getMaximumOccupancy() {
        return maximumOccupancy;
    }

    public double getFloorArea() {
        return floorArea;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    @Override
    public String toString() {
        return "Room[" + id +
                "," + name +
                "," + numberOfFloors +
                "," + roomType +
                "," + numberOfBeds +
                "," + maximumOccupancy +
                "," + floorArea +
                "," + pricePerNight +
                ']';
    }
}