import java.util.*;

// Add-On Service
class Service {
    String name;
    double price;

    Service(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

// Add-On Service Manager
class AddOnServiceManager {

    // reservationID -> list of services
    Map<String, List<Service>> serviceMap = new HashMap<>();

    void addService(String reservationId, Service service) {
        serviceMap.computeIfAbsent(reservationId, k -> new ArrayList<>()).add(service);
    }

    double getTotalCost(String reservationId) {
        double total = 0;
        List<Service> services = serviceMap.get(reservationId);

        if (services != null) {
            for (Service s : services) {
                total += s.price;
            }
        }
        return total;
    }
}

// Main
public class UC7 {
    public static void main(String[] args) {

        AddOnServiceManager manager = new AddOnServiceManager();

        manager.addService("R101", new Service("Breakfast", 500));
        manager.addService("R101", new Service("Airport Pickup", 800));
        manager.addService("R101", new Service("Spa", 1200));

        System.out.println("Total Add-On Cost: ₹" + manager.getTotalCost("R101"));
    }
}