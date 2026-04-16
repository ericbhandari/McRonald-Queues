import java.util.*;

public class McRonald {
    public static final int TIME = 1080;     // 18 hrs * 60 min
    public static final double CHANCE_OF_CUSTOMER = 0.2;

    private static int numCustomers = 0;
    private static int longestQueue = 0;
    private static int totalTime = 0;
    private static int longestTime = 0;

    private static Queue<Customer> queue = new ArrayDeque<>();
    private static Random r = new Random(1);

    public static void run() {
        Customer current = null;

        for (int minute = 0; minute < TIME || current != null || !queue.isEmpty(); minute++) {
            // New customer arrives
            if (minute < TIME && r.nextDouble() < CHANCE_OF_CUSTOMER) {
                queue.add(new Customer(minute));
                numCustomers++;
                if (queue.size() > longestQueue)
                    longestQueue = queue.size();
            }

            // Assign a new customer if none is being served
            if (current == null && !queue.isEmpty()) {
                current = queue.poll();
            }

            // Print queue status
            if (minute < TIME) {
                System.out.print(minute + ": ");
                System.out.println(queue.toString());
            }

            // Serve the current customer
            if (current != null) {
                System.out.println("\t" + current.timeArrived + " is now being served for " + current.timeNeeded + " minutes.");
                current.subtractTime();

                if (current.timeNeeded==0) {
                    int waitTime = minute - current.timeArrived;
                    totalTime += waitTime;
                    if (waitTime > longestTime)
                        longestTime = waitTime;
                    current = null;
                }
            }
        }

        // Summary
        System.out.println("1 queue, 1 service window, probability of arrival = " + CHANCE_OF_CUSTOMER);
        System.out.println("Total customers served = " + numCustomers);
        System.out.println("Average wait time = " + calculateAverage());
        System.out.println("Longest wait time = " + longestTime);
        System.out.println("Longest queue = " + longestQueue);
    }

    public static double calculateAverage() {
        return round((double) totalTime / numCustomers, 1);
    }

    private static double round(double value, int precision) {
        int scale = (int) Math.pow(10, precision);
        return (double) Math.round(value * scale) / scale;
    }
}