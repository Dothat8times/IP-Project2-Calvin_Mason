/**
 * @Author Calvin Bittinger CLIP 77939
 * @Author Mason Brown CLIP 76851
 * class for representing a user in the transport system
 * each user has a balance, the amount of trips they've taken and their time spent riding
 */
public class User {
    private static final int minRidingBalance = 100;
    private String name;
    private int balance;
    private boolean riding;
    private int numTrips;
    private int timeSpentRiding;
    public User(String name, int balance) {
        this.name = name;
        this.balance = balance;
        if(balance < 0) {
            this.balance = 0;
        }
        riding = false;
        numTrips = 0;
        timeSpentRiding = 0;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public boolean isRiding() {
        return riding;
    }
    public int getNumTrips() {
        return numTrips;
    }
    public void addTrip() {
        numTrips++;
    }
    /**
     * @return true if the user has enough money to pay for a bike (100)
     */
    public boolean enoughToRide() { return balance >= minRidingBalance; }

    /**
     * called when user picks up a bike
     */

    public void startRiding() {
        riding = true;
    }

    /**
     * called when user returns a bike
     */
    public void stopRiding() {
        riding = false;
    }

    /**
     * called when user returns a bike, it takes the cost of the trip they just took as input and subtracts it from the
     * users balance
     * @param tripCost not null
     */
    public void payForTrip(int tripCost) {
        balance -= tripCost;

    }

    /**
     * called when user returns a bike, it takes the duration of that trip as input and adds it
     *  to the users total time spend riding
     * @param tripDuration not null
     */
    public void addTripDuration(int tripDuration) {
        timeSpentRiding += tripDuration;
    }

    public int getTimeSpentRiding() {
        return timeSpentRiding;
    }
}
