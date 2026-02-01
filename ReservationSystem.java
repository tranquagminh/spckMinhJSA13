package spckMinhJSA13;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReservationSystem {
    private ArrayList<Accommodation> accommodations;

    public ReservationSystem(String accPath, String roomPath, String roomOfAccPath) {
        this.accommodations = loadAccommodations(accPath, roomPath, roomOfAccPath);
    }

    public ArrayList<Accommodation> loadAccommodations(String accPath, String roomPath, String roomOfAccPath) {
        ArrayList<Accommodation> accommodations = new ArrayList<>();

        // Step 1: Read room_type.csv and create Room objects
        HashMap<Integer, Room> roomMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(roomPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int numberOfFloors = Integer.parseInt(parts[2]);
                String roomType = parts[3];
                int numberOfBeds = Integer.parseInt(parts[4]);
                int maximumOccupancy = Integer.parseInt(parts[5]);
                double floorArea = Double.parseDouble(parts[6]);
                double pricePerNight = Double.parseDouble(parts[7]);

                Room room = new Room(id, name, numberOfFloors, roomType, numberOfBeds,
                                     maximumOccupancy, floorArea, pricePerNight);
                roomMap.put(id, room);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Step 2: Read room_in_accommodation.csv and map accId to list of rooms
        HashMap<Integer, ArrayList<Room>> accRoomMap = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(roomOfAccPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int accId = Integer.parseInt(parts[0]);
                int roomId = Integer.parseInt(parts[1]);

                if (!accRoomMap.containsKey(accId)) {
                    accRoomMap.put(accId, new ArrayList<>());
                }
                Room room = roomMap.get(roomId);
                if (room != null) {
                    accRoomMap.get(accId).add(room);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Step 3: Read accommodation.csv and create Accommodation objects
        try (BufferedReader br = new BufferedReader(new FileReader(accPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    int numFields = parts.length;

                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String address = parts[2];
                    String city = parts[3];

                    Accommodation acc = null;

                    if (numFields == 5) {
                        // Homestay: id, name, address, city, rating
                        float rating = Float.parseFloat(parts[4]);
                        ArrayList<Room> rooms = accRoomMap.getOrDefault(id, new ArrayList<>());
                        acc = new Homestay(id, name, address, city, rooms, rating);

                    } else if (numFields == 6) {
                        // Hotel: id, name, address, city, stars, rating
                        int stars = Integer.parseInt(parts[4]);
                        float rating = Float.parseFloat(parts[5]);
                        ArrayList<Room> rooms = accRoomMap.getOrDefault(id, new ArrayList<>());
                        acc = new Hotel(id, name, address, city, rooms, rating, stars);

                    } else if (numFields == 7) {
                        // Resort: id, name, address, city, stars, hasPrivatePool, rating
                        int stars = Integer.parseInt(parts[4]);
                        boolean hasPrivatePool = parts[5].equalsIgnoreCase("yes");
                        float rating = Float.parseFloat(parts[6]);
                        ArrayList<Room> rooms = accRoomMap.getOrDefault(id, new ArrayList<>());
                        acc = new Resort(id, name, address, city, rooms, rating, stars, hasPrivatePool);

                    } else if (numFields == 10) {
                        // Villa: id, name, address, city, hasPrivatePool, hasWelcomeDrink,
                        //        hasFreeBreakfast, hasGym, maxPeople, costPerNight
                        boolean hasPrivatePool = parts[4].equalsIgnoreCase("yes");
                        boolean hasWelcomeDrink = parts[5].equalsIgnoreCase("yes");
                        boolean hasFreeBreakfast = parts[6].equalsIgnoreCase("yes");
                        boolean hasGym = parts[7].equalsIgnoreCase("yes");
                        int maxPeople = Integer.parseInt(parts[8]);
                        int costPerNight = Integer.parseInt(parts[9]);
                        acc = new Villa(id, name, address, city, hasPrivatePool, hasWelcomeDrink,
                                        hasFreeBreakfast, hasGym, maxPeople, costPerNight);

                    } else if (numFields == 11) {
                        // CruiseShip: id, name, address, city, hasPrivatePool, hasWelcomeDrink,
                        //             hasFreeBreakfast, hasGym, hasPrivateBar, maxPeople, costPerNight
                        boolean hasPrivatePool = parts[4].equalsIgnoreCase("yes");
                        boolean hasWelcomeDrink = parts[5].equalsIgnoreCase("yes");
                        boolean hasFreeBreakfast = parts[6].equalsIgnoreCase("yes");
                        boolean hasGym = parts[7].equalsIgnoreCase("yes");
                        boolean hasPrivateBar = parts[8].equalsIgnoreCase("yes");
                        int maxPeople = Integer.parseInt(parts[9]);
                        int costPerNight = Integer.parseInt(parts[10]);
                        acc = new CruiseShip(id, name, address, city, hasPrivatePool, hasWelcomeDrink,
                                             hasFreeBreakfast, hasGym, maxPeople, costPerNight, hasPrivateBar);
                    }

                    if (acc != null) {
                        accommodations.add(acc);
                    }
                } catch (NumberFormatException e) {
                    // Skip invalid lines
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        this.accommodations = accommodations;
        return accommodations;
    }

    public ArrayList<Accommodation> searchForRoom(String city, int numberOfPeople) {

        return accommodations;
    }

    public ArrayList<Accommodation> searchForRoomByRange(String reservationPath, double priceRoom, double priceTo,
            Date checkin, Date checkout, String city, int numberOfPeople) {
        return accommodations;
    }

    public ArrayList<Accommodation> searchInAdvance(String city, Integer numberOfPeople, String roomType,
            Boolean privatePool, double startQuality, Boolean freeBreakfast, Boolean privateBar) {
        ArrayList<Accommodation> accommodations = new ArrayList<>();
        // Logic to read from file and populate reservations list
        return accommodations;
    }

    public double performReservation(Accommodation acc, Room room, Date checkin, Date checkout) {
        return 0.0;
    }

    public long diffBetweenDays(long dateStart, long dateEnd) {
        long secondsInDay = 24 * 60 * 60;
        return (dateEnd - dateStart) / secondsInDay;
    }
}
