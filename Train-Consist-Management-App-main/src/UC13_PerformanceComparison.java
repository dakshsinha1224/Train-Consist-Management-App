import java.util.*;
import java.util.stream.*;

public class UC13_Performance {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < 100000; i++) {
            list.add(i);
        }

        // Loop
        long start = System.nanoTime();
        List<Integer> evenList = new ArrayList<>();
        for (int num : list) {
            if (num % 2 == 0) {
                evenList.add(num);
            }
        }
        long end = System.nanoTime();
        System.out.println("Loop Time: " + (end - start));

        // Stream
        start = System.nanoTime();
        List<Integer> streamList = list.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        end = System.nanoTime();
        System.out.println("Stream Time: " + (end - start));
    }
}