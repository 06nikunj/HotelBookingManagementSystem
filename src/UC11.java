import java.util.*;

// Booking Task (Thread)
class BookingTask implements Runnable {

    static Queue<String> requestQueue = new LinkedList<>();
    static Map<String, Integer> inventory = new HashMap<>();

    public void run() {

        synchronized (requestQueue) {

            if (!requestQueue.isEmpty()) {

                String roomType = requestQueue.poll();

                synchronized (inventory) {

                    int available = inventory.getOrDefault(roomType, 0);

                    if (available > 0) {
                        inventory.put(roomType, available - 1);
                        System.out.println(Thread.currentThread().getName()
                                + " booked " + roomType);
                    } else {
                        System.out.println(Thread.currentThread().getName()
                                + " failed to book " + roomType);
                    }
                }
            }
        }
    }
}

// Main
public class UC11 {

    public static void main(String[] args) {

        BookingTask.inventory.put("Single", 2);

        BookingTask.requestQueue.add("Single");
        BookingTask.requestQueue.add("Single");
        BookingTask.requestQueue.add("Single");

        Thread t1 = new Thread(new BookingTask(), "Guest-1");
        Thread t2 = new Thread(new BookingTask(), "Guest-2");
        Thread t3 = new Thread(new BookingTask(), "Guest-3");

        t1.start();
        t2.start();
        t3.start();
    }
}
