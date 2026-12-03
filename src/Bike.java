/**
 * @Author Calvin Bittinger CLIP 77939
 * @Author Mason Brown CLIP 76851
 * @Overview: The Bike class manages all relevant data for Bikes
 * Each Bike has its own unique id and a battery level from 0 -> 100.
 */
public class Bike {
    private static final int ridableBattery = 20;
    private static final int MINUTESPERPERCENT = 5;
    private String id;
    private int battery;
    private boolean inUse;
    private User rider;

    /**
     * This attribute is used only for measuring the amount of time a trip takes,
     * in case multiple bikes are out at once which would ruin being able to use
     * lastRegisteredTime from TransportSystem for this purpose.
     *  Not used for anything battery related
     */
    private int timeOfPickup;

    public Bike(String id) {
        this.id = id;
        battery = 100;
        timeOfPickup = 0;
        inUse = false;
        rider = null;
    }
    public String getId() {
        return id;
    }

    public int getBattery() {
        return battery;
    }

    /**
     * Compares two Bikes to each other.
     * This method first compares the battery % of each Bike in which the
     * "Larger" Bike is the one with the higher battery.
     * If both Bikes have the same battery, their ids are compared.
     * The Bike with the smallest identifier in alphabetical order is
     * considered "Larger"
     * @param anotherBike: Bike to be compared to this bike
     * @return >0 if this is "Larger" than anotherBike
     * <0 if this is "Smaller" than anotherBike
     */
    public int compareTo(Bike anotherBike){
        if(this.battery == anotherBike.getBattery()){
            return anotherBike.getId().compareTo(this.id);
        }
        else{
            return this.battery - anotherBike.getBattery();
        }
    }
    public boolean inUse() {
        return inUse;
    }
    /**
     * checks if the bike is at a ridable battery percentage
     * @return true if battery >= 20
     */
    public boolean isRidable() {
        return battery >= ridableBattery;
    }


    /**
     * called when bike gets picked up and is used to calculate the duration of the trip when this bike gets returned
     * @param pickupTime not null
     */
    public void setTimeOfPickup(int pickupTime) {
        timeOfPickup = pickupTime;
    }

    /**
     * used to update the charge of the battery by 1 percent for every minute it's been in a dock (MAX 100)
     * time In minutes needs to be the difference in timeStamp between the current time and the last time
     * @param timeInMinutes not null and >= 0
     */
    public void chargeBattery(int timeInMinutes) {
        battery += timeInMinutes;
        if(battery > 100) {
            battery = 100;
        }
    }

    /**
     * removes the battery used on a trip from battery when bike gets returned
     * @param durationOfTrip not null
     */
    public void updateBattery(int durationOfTrip) {
        battery -= durationOfTrip/MINUTESPERPERCENT;
        if (battery < 0) {
            battery = 0;
        }
    }

    /**
     * called when bike gets returned to change its state to not being used
     */
    public void endRide() {
        inUse = false;
    }

    public int getTimeOfPickup() {
        return timeOfPickup;
    }

    /**
     * called when a user (user) picks up this bike and sets rider to the username of user
     * @param user not null
     */

    public void startRide(User user) {
        rider = user;
        inUse = true;
    }
    /**
     * @pre inUse = true;
     */
    public User getRider() {
        return rider;
    }



}
