public class User {
    private static final int minRidingBalance = 100;
    private String name;
    private int balance;
    private boolean riding;
    private int numTrips;
    public User(String name, int balance) {
        this.name = name;
        this.balance = balance;
        if(balance < 0) {
            this.balance = 0;
        }
        riding = false;
        numTrips = 0;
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

    public void startRiding() {
        riding = true;
    }

    public void stopRiding() {
        riding = false;
    }
    public void payForTrip(int tripCost) {
        balance -= tripCost;

    }

    /**
     * Adds the given amount to the User's balance
     * @param amount: Int value to be added
     * @pre amount > 0
     */
    public void pay(int amount){
        balance += amount;
    }
}
