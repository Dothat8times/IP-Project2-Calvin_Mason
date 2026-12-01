public class User {
    private String name;
    private int balance;
    private boolean riding;
    private int numTrips;
    public User(String name, int balance) {
        this.name = name;
        this.balance = balance;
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
}
