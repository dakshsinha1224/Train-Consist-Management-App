import java.util.HashSet;
import java.util.Set;

public class UC3_UniqueBogieIDs {
    public static void main(String[] args) {
        Set<String> bogieIDs = new HashSet<>();
        bogieIDs.add("BG101");
        bogieIDs.add("BG102");
        bogieIDs.add("BG101"); // duplicate ignored
        System.out.println("Unique Bogie IDs: " + bogieIDs);
    }
}