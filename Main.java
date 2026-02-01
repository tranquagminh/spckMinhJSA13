package spckMinhJSA13;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Main <requirement_number>");
            System.out.println("Example: java Main 1");
            return;
        }

        int req = Integer.parseInt(args[0]);

        // Create output folder if not exists
        java.io.File outputDir = new java.io.File("output");
        if (!outputDir.exists()) {
            outputDir.mkdir();
        }

        ReservationSystem rs = new ReservationSystem(
            "accommodation.csv",
            "room_type.csv",
            "room_in_accommodation.csv"
        );

        switch (req) {
            case 1:
                testReq1(rs);
                break;
            case 2:
                testReq2(rs);
                break;
            default:
                System.out.println("Requirement " + req + " not implemented yet");
        }
    }

    public static void testReq1(ReservationSystem rs) {
        ArrayList<Accommodation> accommodations = rs.loadAccommodations(
            "accommodation.csv",
            "room_type.csv",
            "room_in_accommodation.csv"
        );

        try (PrintWriter writer = new PrintWriter(new FileWriter("output/Req1.txt"))) {
            for (Accommodation acc : accommodations) {
                writer.println(acc.toString());
            }
            System.out.println("Req1: Loaded " + accommodations.size() + " accommodations");
            System.out.println("Output written to output/Req1.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void testReq2(ReservationSystem rs) {
        // Test case 1: City A, 2 people
        ArrayList<Accommodation> result1 = rs.searchForRoom("City A", 2);
        try (PrintWriter writer = new PrintWriter(new FileWriter("output/Req2_1.txt"))) {
            for (Accommodation acc : result1) {
                writer.println(acc.toString());
            }
            System.out.println("Req2_1: Found " + result1.size() + " accommodations");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Test case 2: City B, 3 people
        ArrayList<Accommodation> result2 = rs.searchForRoom("City B", 3);
        try (PrintWriter writer = new PrintWriter(new FileWriter("output/Req2_2.txt"))) {
            for (Accommodation acc : result2) {
                writer.println(acc.toString());
            }
            System.out.println("Req2_2: Found " + result2.size() + " accommodations");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
