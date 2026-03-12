/**
 * Book My Stay App
 * ---------------------------------------
 * Use Case 2: Basic Room Types & Static Availability
 *
 * Demonstrates abstraction, inheritance, and polymorphism
 * for modeling hotel room types before introducing data structures.
 *
 * @author Nikunj
 * @version 2.0
 */

/* ---------------- Abstract Room Class ---------------- */

abstract class Room {

    protected String roomType;
    protected int beds;
    protected int size;
    protected double pricePerNight;

    public Room(String roomType, int beds, int size, double pricePerNight) {
        this.roomType = roomType;
        this.beds = beds;
        this.size = size;
        this.pricePerNight = pricePerNight;
    }

    public void displayRoomDetails() {
        System.out.println("Room Type      : " + roomType);
        System.out.println("Beds           : " + beds);
        System.out.println("Room Size (sq) : " + size);
        System.out.println("Price/Night    : $" + pricePerNight);
    }
}

/* ---------------- Single Room ---------------- */

class SingleRoom extends Room {

    public SingleRoom() {
        super("Single Room", 1, 180, 80.0);
    }
}

/* ---------------- Double Room ---------------- */

class DoubleRoom extends Room {

    public DoubleRoom() {
        super("Double Room", 2, 250, 120.0);
    }
}

/* ---------------- Suite Room ---------------- */

class SuiteRoom extends Room {

    public SuiteRoom() {
        super("Suite Room", 3, 450, 250.0);
    }
}

/* ---------------- UC2 Main Class ---------------- */

public class UC2 {

    public static void main(String[] args) {

        System.out.println("=====================================");
        System.out.println("           BOOK MY STAY APP          ");
        System.out.println("    Hotel Booking Management System  ");
        System.out.println("            Version 2.0              ");
        System.out.println("=====================================\n");

        /* Polymorphism: Room references */

        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        /* Static availability variables */

        int singleRoomAvailability = 5;
        int doubleRoomAvailability = 3;
        int suiteRoomAvailability = 2;

        System.out.println("Available Room Types\n");

        single.displayRoomDetails();
        System.out.println("Available Rooms : " + singleRoomAvailability);
        System.out.println("----------------------------------");

        doubleRoom.displayRoomDetails();
        System.out.println("Available Rooms : " + doubleRoomAvailability);
        System.out.println("----------------------------------");

        suite.displayRoomDetails();
        System.out.println("Available Rooms : " + suiteRoomAvailability);
        System.out.println("----------------------------------");

        System.out.println("\nSystem execution completed.");
    }
}
