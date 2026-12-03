/**
 * @Author Calvin Bittinger CLIP 77939
 * @Author Mason Brown CLIP 76851
 * @Overview: TransportSystem manages Users, Stations and Bikes within Stations.
 *
 */
public class TransportSystem {

    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROWTH_FACTOR = 2;
    private static final int MINUTES_PER_CHUNK = 45;

    private Station[] stations;
    private int stationsSize;
    private User[] users;
    private int usersSize;
    private int lastRegisteredTime;
    private Bike[] ridingBikes;
    private int ridingSize;
    private int lastTripCost;

    /**
     * A TransportSystem manages Users, Stations, and the Bikes within those Stations.
     * At default, there are no Stations, Users or Bikes and Time is 0.
     */
    public TransportSystem(){
        stations = new Station[DEFAULT_CAPACITY];
        stationsSize = 0;
        users = new User[DEFAULT_CAPACITY];
        usersSize = 0;
        lastRegisteredTime = 0;
        ridingBikes = new Bike[DEFAULT_CAPACITY];
        ridingSize = 0;
        lastTripCost = 0;
    }


    /**
     * Retrieves the index of a station with the matching name provided
     * @param stationName: String of the name of the Station
     * @return Integer value of the index of the Station in stations array.
     * @pre hasStation(stationName) == true
     */
    private int stationIndex(String stationName){
        int index = 0;
        boolean found = false;
        do{
            if(stations[index].getName().equals(stationName)){
                found = true;
                index--;
            }
            index++;
        }while(!found && index < stationsSize);
        return index;
    }

    /**
     * Checks the array of Stations to see if it is full.
     * @return True if the station is full, false otherwise.
     * @pre none
     */
    private boolean stationsIsFull(){
        return stationsSize == stations.length;
    }

    /**
     * Increments the size of the stations array by the GROWTH_FACTOR so that
     * more Stations can be added.
     * @pre none
     */
    private void growStations(){
        Station[] temp = new Station[stations.length*GROWTH_FACTOR];
        for(int i = 0; i < stationsSize; i++){
            temp[i] = stations[i];
        }
        stations = temp;
    }

    /**
     * Checks every Station in the system and Bikes being ridden to see
     * if a Bike with a matching ID exists
     * @param bikeId: String ID of the Bike to look for
     * @return True if the Bike already exists in the system, false otherwise.
     * @pre none
     */
    public boolean hasBikeInSystem(String bikeId){
        boolean found = false;
        int index = 0;
        if(stationsSize == 0){
            return false;
        }
        do{
            if(stations[index].hasBike(bikeId)){
                found = true;
            }
            index++;
        }while(!found && index < stationsSize);
        index = 0;
        while(!found && index < ridingSize){
            if(ridingBikes[index].getId().equals(bikeId)){
                found = true;
            }
            index++;
        }
        return found;
    }

    /**
     * hasStation checks the stations array for the station with the same name
     * provided in the parameters.
     * @param stationName: String of the name of the Station to be found.
     * @return True if a Station with a matching name exists in the stations array.
     * @pre none
     */
    public boolean hasStation(String stationName){
        boolean found = false;
        int index = 0;
        if(stationsSize == 0){
            return false;
        }
        do{
            if(stations[index].getName().equals(stationName)){
                found = true;
            }
            index++;
        }while(!found && index < stationsSize);
        return found;
    }

    /**
     * Checks an individual Station in the system to see if it is at capacity.
     * @param stationName: Name of the Station being checked.
     * @return True if the Station is full, false otherwise.
     * @pre hasStation(stationName) == true
     */
    public boolean stationIsFull(String stationName){
        return stations[stationIndex(stationName)].isFull();
    }

    /**
     * Adds a new Station to the system with the name stationName and capacity slots for bikes
     * @param stationName: String name of the new Station
     * @param capacity: Integer maximum amount of Bikes the station can hold
     * @pre hasStation(stationName) == false && capacity > 0
     */
    public void addStation(String stationName, int capacity){
        if(stationsIsFull()){
            growStations();
        }
        stations[stationsSize] = new Station(stationName, capacity);
        stationsSize++;
    }

    /**
     * Adds a new Bike in to the Station with name stationName.
     * @param bikeId: String name of the new Bike's desired id.
     * @param stationName: String name of the Station where the Bike is to be added.
     * @pre bikeInSystem(bikeId) == false && hasStation(stationName) == true &&
     * stationIsFull(stationName) == false
     */
    public void addBike(String bikeId, String stationName){
        stations[stationIndex(stationName)].addBike(bikeId);
    }


    /** Takes a string representing a username and an int representing the starting balance of a user
     * Adds the user to the list of users attribute
     * @param name not already in use by another user and not null
     * @param balance not null
     */
    public void addUser(String name, int balance) {
        if (usersSize < DEFAULT_CAPACITY) {
            users[usersSize] = new User(name, balance);
            usersSize++;
        }
        else {
            User[] newList = new User[users.length+1];
            for (int i=0;i<users.length;i++) {
                newList[i] = users[i];
            }
            newList[users.length] = new User(name, balance);
            users = newList;
        }
    }

    /**
     * Takes a string representing a username and checks the list of registered users for a user with that name
     * @param username
     * @return true if the username already belongs to a registered user, false if not
     */
    public boolean userAlreadyExists(String username) {
        if (usersSize == 0) {
            return false;
        }
        boolean found = false;
        int i = 0;
        do {
            found = users[i].getName().equals(username);
            i++;
        } while (!found && i<usersSize);
        return found;
    }

    /**
     * Takes a username as input and returns the index of the user matching that name
     * @param username userAlreadyExists(username) = true
     * @return index of user
     */
    private int userIndex(String username) {
        boolean found = false;
        int i = -1;
        do {
            i++;
            found = users[i].getName().equals(username);
        } while (!found && i<usersSize);
        return i;
    }

    /**
     * takes username as input and returns whether the user with that username is riding a bike at the moment
     * @param username userAlreadyExists(username) = true
     * @return true if the user with the matching username is currently using a bike and false if not
     */
    public boolean userRiding(String username) { return users[userIndex(username)].isRiding(); }

    /**
     * takes username of a user as input and returns whether they have the minumum balance to start a ride or not
     * @param username not null, userAlreadyExists(username) = true;
     * @return true if user has enough to start a ride, false if not
     */

    public boolean hasEnoughToride(String username) { return users[userIndex(username)].enoughToRide(); }

    /**
     * checks whether a station has a bike with the minimum battery percentage to start a ride
     * @param station not null, hasStation(station) = true
     * @return true if the station has a bike that has 20% battery
     */

    public boolean hasRidableBike(String station) { return stations[stationIndex(station)].hasRidableBike(); }

    /**
     * iterates through all the stations and updates the charge on all their docked bikes
     * if there is a time gap between lastRegisteredTime and timeStamp
     * @param timeStamp not null, >= lastRegisteredTime
     */
    private void updateDockedBikesBattery(int timeStamp) {
        int numMinutesPast = timeStamp - lastRegisteredTime;
        if (numMinutesPast == 0) {
            return;
        }
        for(int i=0;i<stationsSize; i++) {
            if(stations[i].getDockSize() > 0) {
                stations[i].chargeAllBatteries(numMinutesPast);
            }
        }
    }
    /**
     * Handles adding a bike to the ridingBikes array and removing said bike from its dock at its station
     * attaches user to the selected bike as the rider
     * @param station not null and belonging to an existing station
     * @param timestamp not null and >= lastRegisteredTime
     */
    private void growRidingBikes(int userIdx, String station, int timestamp) {
        int stationIdx = stationIndex(station);
        Bike bikeBeingTaken = stations[stationIdx].getBiggestBike();
        bikeBeingTaken.startRide(users[userIdx]);
        bikeBeingTaken.setTimeOfPickup(timestamp);
        if(ridingBikes.length == 0) {
            ridingBikes = new Bike[1];
            ridingBikes[0] = bikeBeingTaken;
            stations[stationIdx].takeBike();
        }
        else {
            stations[stationIdx].takeBike();
            Bike[] newRiding = new Bike[ridingSize+1];
            for(int i=0; i<ridingSize; i++) {
                newRiding[i] = ridingBikes[i];
            }

            newRiding[ridingSize] = bikeBeingTaken;
            ridingBikes = newRiding;
        }
        ridingSize++;
    }
    /**
     * calls all the methods necessary to complete the pickup command
     * so, making the users riding attribute true, updating the battery percentage of all the bikes in docks
     * setting the last registered time to the current time and adding the selected bike to the riding array
     * @param username not null and belonging to a valid user
     * @param station not null and belonging to a valid station(hasRidableBikes = true)
     * @param timestamp not null and >= lastregRsteredTime
     */
    public void pickUp(String username, String station, int timestamp) {
        int userIdx = userIndex(username);
        users[userIdx].startRiding();
        updateDockedBikesBattery(timestamp);
        lastRegisteredTime = timestamp;
        growRidingBikes(userIdx, station, timestamp);


    }

    /**
     * gets bikeId for reply to successful pickUp command
     * @return last bike in ridingBikes list because
     *      this only gets called right after the pickup method
     *      so it will always be the bike that was just picked up
     */
    public String getPickUpBikeId() {
        return ridingBikes[ridingSize-1].getId();
    }

    /**
     * removes a bike from the ridingBikes array
     * @param bike not null and in ridingBikes[]
     */

    private void shrinkRidingBikes(Bike bike) {
        if (ridingSize == 1) {
            ridingBikes = new Bike[--ridingSize];
        }
        else {
            Bike[] newRiding = new Bike[ridingSize-1];
            int j = 0;
            for(int i = 0; i<ridingSize; i++) {
                if(!ridingBikes[i].getId().equals(bike.getId())) {
                    newRiding[j] = ridingBikes[i];
                    j++;
                }
            }
            ridingBikes = newRiding;
            ridingSize--;
        }
    }

    /**
     * gets the index of a bike in the ridingBikes array that someone is returning using the username of the rider
     * @param riderUsername not null and is currently riding a bike
     * @return index in ridingBikes of the bike being used by riderUsername
     */
    private int getReturningBikeRidingIndex(String riderUsername) {
        int ridingIndex = 0;
        String rider = ridingBikes[ridingIndex].getRider().getName();
        while(rider.equals(riderUsername) && ridingIndex < ridingSize) {
            ridingIndex++;
        }

        return --ridingIndex;
    }
    /**
     * calculates the cost of a trip given the duration of said trip
     * @param tripDuration not null
     * @return the cost of the trip in cents
     */

    private int calculateTripCost(int tripDuration) {
        int cost = tripDuration / MINUTES_PER_CHUNK;
        if(tripDuration % MINUTES_PER_CHUNK != 0) {
            cost++;
        }
        return cost * 100;
    }

    /**
     * executes all necessary action for the returning of a bike:
     * changing the users riding attribute to false
     * updating the batteery percentages of bikes that have been in docks this whole time
     * adding the time of the trip to the users total time riding
     * removing the cost of the trip from the users balance
     * taking the bike out of the ridingBikes array and adding it to the station given
     * @param username not null and belongs to a registered user
     * @param station not null and belongs to existing station
     * @param timestamp not null and is greater than or equal to lastRegisteredTime
     */

    public void returnBike(String username, String station, int timestamp) {
        int userIdx = userIndex(username);
        users[userIdx].stopRiding();
        users[userIdx].addTrip();
        updateDockedBikesBattery(timestamp);
        Bike bikeGettingReturned = ridingBikes[getReturningBikeRidingIndex(username)];
        bikeGettingReturned.endRide();
        int tripDuration = timestamp - bikeGettingReturned.getTimeOfPickup();
        users[userIdx].addTripDuration(tripDuration);
        bikeGettingReturned.updateBattery(tripDuration);
        int tripCost = calculateTripCost(tripDuration);
        users[userIdx].payForTrip(tripCost);
        lastTripCost = tripCost;
        shrinkRidingBikes(bikeGettingReturned);
        stations[stationIndex(station)].returnBike(bikeGettingReturned);

        lastRegisteredTime = timestamp;

    }


    public int getLastTripCost() {
        return lastTripCost;
    }

    /**
     * Checks a specific Stations in stations to see if it is full
     * @param stationName: String of the Station's name to be checked
     * @return True if the Station is empty, False otherwise.
     * @pre hasStation(stationName) == true (same precondition as stationIndex)
     */
    public boolean stationIsEmpty(String stationName){
        return stations[stationIndex(stationName)].isEmpty();
    }

    /**
     * Updates the system with a new given time
     * @param newTime: Int value of the new time
     * @pre newTime >= 0 and newTime >= lastRegisteredTime
     */
    public void updateTime(int newTime){
        updateDockedBikesBattery(newTime);
        lastRegisteredTime = newTime;
    }

    /**
     * Provides the capacity of the stationName Station
     * @param stationName: String name of the desired Station
     * @return Int value of the max capacity of the Station
     * @pre hasStation(stationName) == true
     */
    public int getStationCapacity(String stationName){
        return stations[stationIndex(stationName)].getCapacity();
    }

    /**
     * Provides the amount of Bikes docked at the stationName Station
     * @param stationName: String name of the desired Station
     * @return Int value of the amount of Bikes docked at the Station
     * @pre hasStation(stationName) == true && stationIsEmpty(stationName) == false.
     */
    public int getStationDockedAmount(String stationName){
        return stations[stationIndex(stationName)].getDockSize();
    }

    /**
     * Provides a BikeIterator for a given Station (used to display all bikes
     * at the station).
     * @param stationName: String name of the desired Station
     * @return BikeIterator for the array of Bikes at the Station
     * @pre hasStation(stationName) == true && stationIsEmpty(stationName) == false.
     */
    public BikeIterator getBikeIterator(String stationName){
        return stations[stationIndex(stationName)].getBikeIterator();
    }

    /**
     * Adds the amount to the User with the name userName's balance
     * @param userName: String name of the User to be paid
     * @param amount: Int value of the amount to be paid
     * @pre userAlreadyRegistered(userName) == true && amount > 0
     */
    public void addBalanceToUser(String userName, int amount){
        users[userIndex(userName)].increaseBalance(amount);
    }

    /**
     * Provides the balance of the User with the name userName
     * @param userName: String name of the User
     * @return Int value of the User's balance
     * @pre userAlreadyRegistered(userName) == true
     */
    public int getUserBalance(String userName){
        return users[userIndex(userName)].getBalance();
    }

    /**
     * Checks the array of Users to see if any have completed at least one trip
     * @return True if a trip has been completed, False otherwise
     */
    public boolean hasTripsInSystem(){
        boolean found = false;
        int i = 0;
        while(!found && i<usersSize){
            if(users[i].hasTrips()){
                found = true;
            }
            i++;
        }
        return found;
    }
    /**
     * Searches the array of Users to find the highest amount of completed trips
     * @return The highest total trips completed out of all Users
     * @pre hasTrips() == true
     */
    private int mostTripsInSystem(){
        int highest = users[0].getNumTrips();
        for(int i = 1; i < usersSize; i++){
            if(users[i].hasMoreTrips(highest)){
                highest = users[i].getNumTrips();
            }
        }
        return highest;
    }

    /**
     * Searches through the array of Users and returns an array of Users
     * exclusively with the amount of trips designated
     * @param trips: Int amount of trips for Users to have
     * @return An Array of all Users in the System that have the same amount
     * of trips
     * @pre trips > 0
     */
    private User[] getUsersWithTrips(int trips){
        User[] topArray = new User[amountUsersWithTrips(trips)];
        int size = 0;
        for(int i = 0; i < usersSize; i++){
            if(users[i].hasAmountTrips(trips)){
                topArray[size] = users[i];
                size++;
            }
        }
        return topArray;
    }

    /**
     * Searches the array of Users and finds how many have a specific
     * amount of trips registered
     * @param trips: Int amount of trips for Users to have
     * @return The total amount of Users that share the designated amount
     * of trips
     * @pre none
     */
    private int amountUsersWithTrips(int trips){
        int count = 0;
        for(int i = 0; i < usersSize; i++){
            if(users[i].hasAmountTrips(trips)){
                count++;
            }
        }
        return count;
    }

    /**
     * Searches the given array within the given bounds to find the index of
     * the User with the "Smallest" value.
     * @param inArray: Array of Users to be searched
     * @param start: Starting index for the search
     * @param end: Ending index for the search
     * @return Int index of the smallest User within the bounds
     * @pre start >= 0 && end < inArray.length && end > start
     */
    private int smallestUserIndex(User[] inArray, int start,int end){
        User smallestUser = inArray[start];
        int smallestIndex = start;
        for(int i = start+1; i < end; i++){
            if(smallestUser.compareTo(inArray[i]) > 0){
                smallestUser = inArray[i];
                smallestIndex = i;
            }
        }
        return smallestIndex;
    }

    /**
     * Swaps two Users in the given array from the two given indexes
     * @param inArray: Array of Users to swap the Users in
     * @param first: Int index of the first User to be swapped
     * @param second: Int index of the second User to be swapped
     * @pre both first and second >= 0 and < inArray.length
     */
    private void swapUsersInArray(User[] inArray, int first, int second){
        User tempUser = inArray[first];
        inArray[first] = inArray[second];
        inArray[second] = tempUser;
    }

    /**
     * Sorts a given array of Users from smallest -> largest.
     * For definitions of "smaller" and "larger" users, see the
     * User compareTo method.
     * @param argUsers: Array of Users to be sorted
     * @pre argUsers is a non-null array of Users
     */
    private void sortUserArray(User[] argUsers){
        int max = argUsers.length;
        for(int i = 0; i < max-1; i++){
            int smallestIndex = smallestUserIndex(argUsers,i,max);
            swapUsersInArray(argUsers,i,smallestIndex);
        }
    }

    /**
     * Provides an iterator for a list of Users with the most trips in the system
     * The array within the iterator is sorted before being passed.
     * @return UserIterator of the Users with the most Trips
     * @pre hasTripsInSystem() == true
     */
    public UserIterator getUserIterator(){
        int mostTrips = mostTripsInSystem();
        User[] tempArray = getUsersWithTrips(mostTrips);
        sortUserArray(tempArray);
        return new UserIterator(tempArray);
    }
}
