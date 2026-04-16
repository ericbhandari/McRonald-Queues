public class Customer {

    public static int totalCustomers=0;
    public int timeArrived;
    public int timeNeeded;

    public Customer(int timeArrived){
        this.timeArrived=timeArrived;
        timeNeeded=5;
        //timeNeeded = (int)(2+Math.random()*4);
        totalCustomers++;
    }


    public int getTimeArrived(){
        return timeArrived;
    }

    public int getTime(){
        return timeNeeded;
    }

    public void subtractTime(){
        if (timeNeeded>0)
         timeNeeded--;
    }

    public static int getTotalCustomers(){
        return totalCustomers;
    }
}