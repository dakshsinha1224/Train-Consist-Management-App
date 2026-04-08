import java.util.ArrayList;
import java.util.List;

public class UC2_PassengerBogies {
    public static void main(String[] args) {
        List<String> passengerBogies = new ArrayList<>();

        // Add bogies
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");
        System.out.println("After adding bogies: " + passengerBogies);

        // Remove AC Chair
        passengerBogies.remove("AC Chair");
        System.out.println("After removing AC Chair: " + passengerBogies);

        // Check existence
        System.out.println("Contains Sleeper? " + passengerBogies.contains("Sleeper"));
    }
}