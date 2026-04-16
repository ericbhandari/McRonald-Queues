import java.util.*;

public class McRonaldPQ {
    
    // Class constants, use these variables instead of hardcoded values
    public static final int TIME = 1080;     // 18 hrs * 60 min
    public static double CHANCE_OF_CUSTOMER = 0.2;
    
    private static int longestQueue = 0;
    
    // Arrays: index 0=Freshman, 1=Sophomore, 2=Junior, 3=Senior
    private static int[] longestWaitTimes = new int[4];
    private static int[] numCustomers = new int[4];
    private static int[] totalWaitTimes = new int[4];
    
    // Single shared Random instance with fixed seed
    static Random r = new Random(1);
    
    private static PriorityQueue<PriorityCustomer> pq = new PriorityQueue<>();
    
    public static void run() {
        PriorityCustomer currentCustomer = null;
        
        for(int t = 0; t < TIME || currentCustomer != null || !pq.isEmpty(); t++) {
            
            // During simulation time, new customers may arrive
            if(t < TIME) {
                if(r.nextDouble() < CHANCE_OF_CUSTOMER) {
                    pq.add(new PriorityCustomer(t, r)); // Pass shared Random here
                    if(pq.size() > longestQueue)
                        longestQueue = pq.size();
                }
                // Uncomment to debug queue at each time
                // System.out.println(t + ": " + pq);
            }
            
            // If no one is being served, serve next customer in PQ
            if(currentCustomer == null && !pq.isEmpty())
                currentCustomer = pq.remove();
            
            if(currentCustomer == null)
                continue;
            
            // Serve current customer for 1 minute
            currentCustomer.cookTime--;
            
            // If customer finished cooking
            if(currentCustomer.cookTime == 0) {
                int waitTime = t - currentCustomer.arrivalTime;
                int gradeIndex = currentCustomer.gradeLevel;
                
                if(waitTime > longestWaitTimes[gradeIndex])
                    longestWaitTimes[gradeIndex] = waitTime;
                
                totalWaitTimes[gradeIndex] += waitTime;
                numCustomers[gradeIndex]++;
                
                // Done with current customer
                currentCustomer = null;
            }
        }
        
        // Report results
        System.out.println("1 queue, 1 service window, probability of arrival = " + CHANCE_OF_CUSTOMER);
        
        int totalCustomers = 0;
        for(int i = 0; i < numCustomers.length; i++){
            System.out.println(PriorityCustomer.grades[i] + " customers: " + numCustomers[i]);
            totalCustomers += numCustomers[i];
        }
        System.out.println("Total customers: " + totalCustomers + "\n");
        
        int totalTime = 0;
        for(int i = 0; i < totalWaitTimes.length; i++){
            double avgWait = (double) totalWaitTimes[i] / numCustomers[i];
            System.out.println(PriorityCustomer.grades[i] + " average wait: " + Math.round(avgWait * 10.0) / 10.0);
            totalTime += totalWaitTimes[i];
        }
        double overallAvg = (double) totalTime / totalCustomers;
        System.out.println("Average wait: " + (Math.round(overallAvg * 10.0) / 10.0) + "\n");
        
        for(int i = 0; i < longestWaitTimes.length; i++){
            System.out.println(PriorityCustomer.grades[i] + " longest wait: " + longestWaitTimes[i]);
        }
    }
    
    public static void main(String[] args) {
        run();
    }
}