import java.util.*;

public class UC19_BinarySearch {
    public static void main(String[] args) {
        String[] ids = {"B1", "B2", "B3", "B4"};

        String key = "B3";
        int low = 0, high = ids.length - 1;
        boolean found = false;

        while (low <= high) {
            int mid = (low + high) / 2;

            int res = key.compareTo(ids[mid]);

            if (res == 0) {
                found = true;
                break;
            } else if (res > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println(found ? "Found" : "Not Found");
    }
}