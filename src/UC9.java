import java.util.*;

// Custom Exception
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Validator
class InvalidBookingValidator {

    static void validate(String roomType, Map<String, Integer> inventory)
            throws InvalidBookingException {

        // Validate room type
        if (!inventory.containsKey(roomType)) {
            throw new InvalidBookingException("Invalid room type.");
        }

        // Validate availability
        if (inventory.get(roomType) <= 0) {
            throw new InvalidBookingException("No rooms available for " + roomType);
        }
    }
}

// Main Class
public class UC9 {

    public static void main(String[] args) {

        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Single", 2);
        inventory.put("Double", 0);
        inventory.put("Suite", 1);

        String requestedRoom = "Double"; // Guest input

        try {

            // Validate booking input
            InvalidBookingValidator.validate(requestedRoom, inventory);

            // If valid → process booking
            inventory.put(requestedRoom, inventory.get(requestedRoom) - 1);
            System.out.println("Booking confirmed for " + requestedRoom);

        } catch (InvalidBookingException e) {

            // Graceful failure message
            System.out.println("Booking Failed: " + e.getMessage());

        }

        System.out.println("System running safely...");
    }
}