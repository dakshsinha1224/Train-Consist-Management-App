import java.util.*;

public class UC18_LinearSearch {
    public static void main(String[] args) {
        String[] ids = {"B1", "B2", "B3", "B4"};
        String key = "B3";

        boolean found = false;

        for (String id : ids) {
            if (id.equals(key)) {
                found = true;
                break;
            }
        }

        System.out.println(found ? "Found" : "Not Found");
    }
}