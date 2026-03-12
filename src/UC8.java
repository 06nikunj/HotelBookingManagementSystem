import java.util.*;

// Reservation
class Reservation {
    String guestName;
    String roomType;

    Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String toString() {
        return guestName + " booked " + roomType;
    }
}

// Booking History
class BookingHistory {
    List<Reservation> history = new ArrayList<>();

    void addReservation(Reservation r) {
        history.add(r);
    }

    List<Reservation> getHistory() {
        return history;
    }
}

// Report Service
class BookingReportService {

    void showReport(List<Reservation> history) {
        System.out.println("Booking History Report:");
        for (Reservation r : history) {
            System.out.println(r);
        }
        System.out.println("Total Bookings: " + history.size());
    }
}

// Main
public class UC8 {
    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();

        history.addReservation(new Reservation("Rahul", "Single"));
        history.addReservation(new Reservation("Priya", "Suite"));
        history.addReservation(new Reservation("Amit", "Double"));

        BookingReportService report = new BookingReportService();
        report.showReport(history.getHistory());
    }
}