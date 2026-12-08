import java.util.TreeSet;

public class ApiResponseMonitor {
    public static void main(String[] args) {
        TreeSet<Integer> responseTimes = new TreeSet<>();
        responseTimes.add(120);
        responseTimes.add(250);
        responseTimes.add(80);
        responseTimes.add(450);
        responseTimes.add(300);
        responseTimes.add(250);
        responseTimes.add(180);
        responseTimes.add(500);

        System.out.println("API Response Times (Ascending Order):");
        System.out.println(responseTimes);

        if (!responseTimes.isEmpty()) {
            System.out.println("\nFastest Response Time: "
                    + responseTimes.first() + " ms");
            System.out.println("Slowest Response Time: "
                    + responseTimes.last() + " ms");
        }
        int threshold = 200;

        System.out.println("\nThreshold: " + threshold + " ms");
        System.out.println("Higher(): " + responseTimes.higher(threshold));
        System.out.println("Lower(): " + responseTimes.lower(threshold));
        System.out.println("Ceiling(): " + responseTimes.ceiling(threshold));
        System.out.println("Floor(): " + responseTimes.floor(threshold));

        System.out.println("\nCritical Response Times (> 300 ms):");
        for (Integer time : responseTimes) {
            if (time > 300) {
                System.out.println(time + " ms");
            }
        }
        responseTimes.remove(450);

        System.out.println("\nAfter Removing Invalid Record (450 ms):");
        System.out.println(responseTimes);

        System.out.println("\nResponse Times (Descending Order):");
        for (Integer time : responseTimes.descendingSet()) {
            System.out.println(time + " ms");
        }
        System.out.println("\nTotal Unique Response Times: "
                + responseTimes.size());
    }
}