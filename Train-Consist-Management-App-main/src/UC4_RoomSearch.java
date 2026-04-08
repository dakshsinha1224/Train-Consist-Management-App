import java.util.ArrayList;
import java.util.List;

/**
 * UC4 - Room Search & Availability Check
 * Demonstrates read-only access to available rooms.
 *
 * @author Lakshmi M
 * @version 1.0
 */
class Room {
    String type;
    int availableCount;
    double pricePerNight;

    Room(String type, int availableCount, double pricePerNight) {
        this.type = type;
        this.availableCount = availableCount;
        this.pricePerNight = pricePerNight;
    }

    @Override
    public String toString() {
        return type + " | Available: " + availableCount + " | Price: $" + pricePerNight;
    }
}

public class UC4_RoomSearch {
    public static void main(String[] args) {
        // Inventory of rooms
        List<Room> inventory = new ArrayList<>();
        inventory.add(new Room("Single", 5, 50.0));
        inventory.add(new Room("Double", 0, 80.0)); // unavailable
        inventory.add(new Room("Suite", 2, 150.0));

        System.out.println("=== Available Rooms ===");

        // Display only rooms with availability > 0
        inventory.stream()
                .filter(room -> room.availableCount > 0)
                .forEach(System.out::println);
    }
}