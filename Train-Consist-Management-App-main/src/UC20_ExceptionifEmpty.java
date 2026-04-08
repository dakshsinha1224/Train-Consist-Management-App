import java.util.*;

public class UC20_SearchException {
    public static void main(String[] args) {
        List<String> bogies = new ArrayList<>();

        try {
            if (bogies.isEmpty()) {
                throw new IllegalStateException("No bogies available for search!");
            }

            // search logic here

        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}