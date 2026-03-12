import java.util.*;

// Room Domain Model
class Room {
    private String roomType;
    private double price;
    private String amenities;

    public Room(String roomType, double price, String amenities) {
        this.roomType = roomType;
        this.price = price;
        this.amenities = amenities;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }

    public String getAmenities() {
        return amenities;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + roomType);
        System.out.println("Price: ₹" + price);
        System.out.println("Amenities: " + amenities);
        System.out.println("---------------------------");
    }
}


// Inventory (State Holder)
class Inventory {
    private Map<String, Integer> availability = new HashMap<>();

    public void addRoom(String roomType, int count) {
        availability.put(roomType, count);
    }

    public int getAvailability(String roomType) {
        return availability.getOrDefault(roomType, 0);
    }

    public Map<String, Integer> getAllAvailability() {
        return availability;
    }
}


// Search Service (Read-Only Access)
class SearchService {

    public void searchRooms(Inventory inventory, Map<String, Room> roomCatalog) {

        System.out.println("Available Rooms:\n");

        for (String roomType : inventory.getAllAvailability().keySet()) {

            int available = inventory.getAvailability(roomType);

            // Validation logic → only rooms with availability > 0
            if (available > 0) {

                Room room = roomCatalog.get(roomType);

                if (room != null) {
                    room.displayDetails();
                    System.out.println("Available Rooms: " + available);
                    System.out.println();
                }
            }
        }
    }
}


// Main Class
public class UC4 {

    public static void main(String[] args) {

        // Inventory setup
        Inventory inventory = new Inventory();
        inventory.addRoom("Single", 5);
        inventory.addRoom("Double", 0);
        inventory.addRoom("Suite", 2);

        // Room catalog
        Map<String, Room> roomCatalog = new HashMap<>();

        roomCatalog.put("Single", new Room("Single", 2000, "WiFi, TV"));
        roomCatalog.put("Double", new Room("Double", 3500, "WiFi, TV, AC"));
        roomCatalog.put("Suite", new Room("Suite", 6000, "WiFi, TV, AC, Mini Bar"));

        // Guest initiates search
        SearchService searchService = new SearchService();
        searchService.searchRooms(inventory, roomCatalog);
    }
}