import java.util.Random;

public class PriorityCustomer implements Comparable<PriorityCustomer> {
    public static final String[] grades = {"Freshman", "Sophomore", "Junior", "Senior"};
    
    public int arrivalTime;
    public int cookTime = 5;  // Fixed cook time
    public int gradeLevel;    // 0 = Freshman, ..., 3 = Senior
    public String priority;
    
    public PriorityCustomer(int t, Random sharedRandom) {
        arrivalTime = t;
        gradeLevel = sharedRandom.nextInt(4); // Use shared Random instance for consistency
        priority = grades[gradeLevel];
    }
    
    @Override
    public int compareTo(PriorityCustomer other) {
        // Higher gradeLevel = higher priority (Seniors first)
        if(this.gradeLevel != other.gradeLevel) {
            return Integer.compare(other.gradeLevel, this.gradeLevel);
        }
        // If same gradeLevel, earlier arrival has priority
        return Integer.compare(this.arrivalTime, other.arrivalTime);
    }
    
    @Override
    public String toString() {
        return priority + " (Arrived " + arrivalTime + ")";
    }
}