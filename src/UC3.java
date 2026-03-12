/**
 * Book My Stay App
 * ---------------------------------------
 * Use Case 3: Centralized Room Inventory Management
 *
 * This program introduces a centralized inventory system
 * using HashMap to store and manage room availability.
 *
 * @author Nikunj
 * @version 3.0
 */

import java.util.HashMap;
import java.util.Map;

/* ---------------- Inventory Manager ---------------- */

class RoomInventory {

    // Centralized storage of room availability
    private HashMap<String, Integer> inventory;

    // Constructor initializes room availability
    public RoomInventory() {

        inventory = new HashMap<>();

        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }

    /* Retrieve availability */
    public int getAvailability(String roomType) {

        return inventory.getOrDefault(roomType, 0);
    }

    /* Update availability */
    public void updateAvailability(String roomType, int newCount) {

        inventory.put(roomType, newCount);
    }

    /* Display current inventory */
    public void displayInventory() {

        System.out.println("\n------ Current Room Inventory ------");

        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {

            System.out.println(entry.getKey() + " : " + entry.getValue() + " rooms available");
        }
    }
}

/* ---------------- UC3 Main Class ---------------- */

public class UC3 {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("           BOOK MY STAY APP          ");
        System.out.println("    Hotel Booking Management System  ");
        System.out.println("            Version 3.0              ");
        System.out.println("=====================================");

        // Initialize inventory system
        RoomInventory inventory = new RoomInventory();

        // Display initial inventory
        inventory.displayInventory();

        // Check availability example
        System.out.println("\nChecking availability for Double Room...");
        int available = inventory.getAvailability("Double Room");
        System.out.println("Available Double Rooms: " + available);

        // Update inventory
        System.out.println("\nUpdating inventory (booking 1 Double Room)...");
        inventory.updateAvailability("Double Room", available - 1);

        // Display updated inventory
        inventory.displayInventory();

        System.out.println("\nSystem execution completed.");
    }
}