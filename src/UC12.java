import java.io.*;
import java.util.*;

// Reservation (Serializable)
class Reservation implements Serializable {
    String guestName, roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String toString() {
        return guestName + " booked " + roomType;
    }
}

public class UC12 {

    static String FILE = "data.ser";

    // Save system state
    static void saveState(List<Reservation> bookings, Map<String,Integer> inventory) {
        try (ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream(FILE))) {

            out.writeObject(bookings);
            out.writeObject(inventory);

            System.out.println("State saved successfully.");

        } catch (Exception e) {
            System.out.println("Error saving state.");
        }
    }

    // Load system state
    static void loadState() {
        try (ObjectInputStream in =
                new ObjectInputStream(new FileInputStream(FILE))) {

            List<Reservation> bookings = (List<Reservation>) in.readObject();
            Map<String,Integer> inventory = (Map<String,Integer>) in.readObject();

            System.out.println("Recovered Bookings:");
            for (Reservation r : bookings)
                System.out.println(r);

            System.out.println("Recovered Inventory: " + inventory);

        } catch (Exception e) {
            System.out.println("No previous data found. Starting fresh.");
        }
    }

    public static void main(String[] args) {

        // Example system state
        List<Reservation> bookings = new ArrayList<>();
        bookings.add(new Reservation("Rahul","Single"));
        bookings.add(new Reservation("Priya","Suite"));

        Map<String,Integer> inventory = new HashMap<>();
        inventory.put("Single",2);
        inventory.put("Suite",1);

        saveState(bookings, inventory);   // simulate shutdown
        loadState();                      // simulate restart
    }
}