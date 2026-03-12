import java.util.*;

// Reservation
class Reservation {
    String id, roomType;

    Reservation(String id, String roomType) {
        this.id = id;
        this.roomType = roomType;
    }
}

// Cancellation Service
class CancellationService {

    Map<String, Reservation> bookings = new HashMap<>();
    Map<String, Integer> inventory = new HashMap<>();
    Stack<String> rollbackStack = new Stack<>();

    void addBooking(Reservation r) {
        bookings.put(r.id, r);
        inventory.put(r.roomType, inventory.getOrDefault(r.roomType, 0) - 1);
    }

    void cancelBooking(String id) {

        if (!bookings.containsKey(id)) {
            System.out.println("Cancellation Failed: Booking not found.");
            return;
        }

        Reservation r = bookings.remove(id);

        // Rollback room ID
        rollbackStack.push(id);

        // Restore inventory
        inventory.put(r.roomType, inventory.getOrDefault(r.roomType, 0) + 1);

        System.out.println("Booking " + id + " cancelled successfully.");
    }
}

// Main
public class UC10 {
    public static void main(String[] args) {

        CancellationService service = new CancellationService();

        service.inventory.put("Single", 5);

        service.addBooking(new Reservation("B101", "Single"));
        service.cancelBooking("B101");

        service.cancelBooking("B101"); // invalid cancellation
    }
}