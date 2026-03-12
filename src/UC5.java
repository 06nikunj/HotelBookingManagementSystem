import java.util.*;

// Reservation class represents a guest booking request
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

    public void displayReservation() {
        System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
    }
}


// Booking Request Queue
class BookingRequestQueue {

    // Queue to store booking requests
    private Queue<Reservation> requestQueue = new LinkedList<>();

    // Add request to queue
    public void addRequest(Reservation reservation) {
        requestQueue.add(reservation);
        System.out.println("Booking request added to queue.");
    }

    // Display all requests in order
    public void showQueue() {
        System.out.println("\nCurrent Booking Request Queue:");

        for (Reservation r : requestQueue) {
            r.displayReservation();
        }
    }
}


// Main class
public class UC5 {

    public static void main(String[] args) {

        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Guests submit booking requests
        Reservation r1 = new Reservation("Rahul", "Single");
        Reservation r2 = new Reservation("Priya", "Suite");
        Reservation r3 = new Reservation("Amit", "Double");

        // Requests added in arrival order
        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        // Show queue order
        bookingQueue.showQueue();
    }
}