import java.util.*;

// Reservation (Booking Request)
class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}


// Inventory Service
class InventoryService {

    private Map<String, Integer> inventory = new HashMap<>();

    public void addRoomType(String roomType, int count) {
        inventory.put(roomType, count);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrementRoom(String roomType) {
        int current = inventory.get(roomType);
        inventory.put(roomType, current - 1);
    }

    public void showInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " : " + inventory.get(type));
        }
    }
}


// Booking Service
class BookingService {

    // Queue for booking requests (FIFO)
    private Queue<Reservation> requestQueue = new LinkedList<>();

    // Set to ensure unique room IDs
    private Set<String> allocatedRoomIds = new HashSet<>();

    // Map room type → allocated room IDs
    private Map<String, Set<String>> allocatedRoomsByType = new HashMap<>();

    // Add request to queue
    public void addRequest(Reservation reservation) {
        requestQueue.add(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    // Process booking requests
    public void processBookings(InventoryService inventory) {

        while (!requestQueue.isEmpty()) {

            Reservation r = requestQueue.poll();

            String roomType = r.getRoomType();
            String guest = r.getGuestName();

            System.out.println("\nProcessing request for " + guest);

            // Check availability
            if (inventory.getAvailability(roomType) > 0) {

                // Generate unique room ID
                String roomId = roomType + "-" + UUID.randomUUID().toString().substring(0, 5);

                // Ensure uniqueness using Set
                while (allocatedRoomIds.contains(roomId)) {
                    roomId = roomType + "-" + UUID.randomUUID().toString().substring(0, 5);
                }

                allocatedRoomIds.add(roomId);

                // Map room type → allocated IDs
                allocatedRoomsByType
                        .computeIfAbsent(roomType, k -> new HashSet<>())
                        .add(roomId);

                // Update inventory
                inventory.decrementRoom(roomType);

                System.out.println("Reservation Confirmed!");
                System.out.println("Guest: " + guest);
                System.out.println("Room Type: " + roomType);
                System.out.println("Allocated Room ID: " + roomId);

            } else {
                System.out.println("No rooms available for " + roomType);
            }
        }
    }

    public void showAllocatedRooms() {
        System.out.println("\nAllocated Rooms:");

        for (String type : allocatedRoomsByType.keySet()) {
            System.out.println(type + " → " + allocatedRoomsByType.get(type));
        }
    }
}


// Main Class
public class UC6 {

    public static void main(String[] args) {

        InventoryService inventory = new InventoryService();

        inventory.addRoomType("Single", 2);
        inventory.addRoomType("Double", 1);
        inventory.addRoomType("Suite", 1);

        BookingService bookingService = new BookingService();

        // Booking requests (FIFO)
        bookingService.addRequest(new Reservation("Rahul", "Single"));
        bookingService.addRequest(new Reservation("Priya", "Suite"));
        bookingService.addRequest(new Reservation("Amit", "Single"));
        bookingService.addRequest(new Reservation("Neha", "Double"));

        // Process reservations
        bookingService.processBookings(inventory);

        bookingService.showAllocatedRooms();
        inventory.showInventory();
    }
}