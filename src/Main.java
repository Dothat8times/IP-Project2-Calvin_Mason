/**
 * @Author Calvin Bittinger CLIP 77939
 * @Author Mason (*TO BE FILLED IN*)
 * @Overview: In the Main class is the command interpreter for the program.
 * The command interpreter applies multiple operations on a TransportSystem object.
 * Current Functionalities include :
 * 'exit' : to exit the program.
 * 'install' : to install a new Station.
 */

import java.util.Scanner;
public class Main {
    private static final String EXIT_CMD = "exit";
    private static final String INSTALL_CMD = "install";
    private static final String ADD_CMD = "add";
    private static final String REGISTER_CMD = "register";
    private static final String PICKUP_CMD = "pickup";
    private static final String RETURN_CMD = "return";
    private static final String STATION_CMD = "station";
    private static final String PAY_CMD = "pay";
    private static final String TOP_CMD = "top";
    private static final String INVALID_CMD_REPLY = "Invalid command.\n";
    private static final String EXIT_REPLY = "Application exited.\n";
    private static final String STATION_ALREADY_EXISTS = "Station %s already exists.%n";
    private static final String INVALID_CAPACITY = "Station %s cannot be created with %d docking stations.%n";
    private static final String INSTALL_REPLY = "Station %s is available with %d docking stations.%n";
    private static final String BIKE_ALREADY_EXISTS = "Bike %s already exists.%n";
    private static final String STATION_NOT_FOUND = "Station %s not found.%n";
    private static final String NO_DOCK_AVAILABLE = "Station %s does not have available docks.%n";
    private static final String ADD_REPLY = "Station %s now has bike %s in one of its docking stations.%n";
    private static final String USER_ALREADY_REGISTERED = "User %s already registered.%n";
    private static final String REGISTER_REPLY = "User %s successfully registered with balance %.2f euros.%n";
    private static final String USER_NOT_REGISTERED = "User %s not registered.%n";
    private static final String USER_ALREADY_RIDING = "User %s already riding.%n";
    private static final String INSUFFICIENT_BALANCE = "Insufficient balance.%n";
    private static final String NO_BIKE_AVAILABLE = "No bike available.%n";
    private static final String PICKUP_REPLY = "Bike %s unlocked.%n";
    private static final String USER_NOT_RIDING = "User %s is not riding.%n";
    private static final String STATION_FULL = "Station %s is full.%n";
    private static final String RETURN_REPLY = "Cost: %f euros.%n";
    private static final String STATION_HAS_NO_BIKES = "Station %s has no bikes.%n";
    private static final String STATION_REPLY = "%s: %d/%d docks occupied.\n %d, %d%%.\n %d, %d%%.%n";
    private static final String INVALID_AMOUNT = "Invalid amount %f euros.%n";
    private static final String PAY_REPLY = "%s has a balance of %f euros.%n";
    private static final String NO_TRIPS_REGISTERED = "No trips registered.%n";
    private static final String TOP_REPLY = "%s, %d, $d minutes.%n";
    private static final double CENTS_IN_EURO = 100.00;
    private static final String STATION_REPLY = "%s: %d/%d docks occupied.%n";
    private static final String BIKE_LIST_FORMAT = "%s, %d%%.%n";
    private static final String INVALID_AMOUNT = "Invalid amount %.2f euros.%n";
    private static final String PAY_REPLY = "%s has a balance of %.2f euros.%n";
    private static final String NO_TRIPS_REGISTERED = "No trips registered.\n";
    private static final String TOP_REPLY_FORMAT = "%s, %d, %d minutes.%n";

    /**
     * Reads in the desired bikeName and attempts to add it to the desired stationName.
     * Prints out appropriate error messages if the user attempts to add a Bike that
     * already exists, add a Bike to a Station that does not exist, or add a Bike to a
     * Station that is full.
     * If all conditions are met, the Bike is added to the desired Station.
     * @param in: Open and non-null Scanner
     * @param tSystem: Non-null TransportSystem
     * @pre Scanner is open and initialized.
     */
    private static void runAddCommand(Scanner in, TransportSystem tSystem){
        String bikeName = in.next();
        String stationName = in.next();
        if(tSystem.hasBikeInSystem(bikeName)){
            System.out.printf(BIKE_ALREADY_EXISTS, bikeName);
        }
        else if(!tSystem.hasStation(stationName)){
            System.out.printf(STATION_NOT_FOUND, stationName);
        }
        else if(tSystem.stationIsFull(stationName)){
            System.out.printf(NO_DOCK_AVAILABLE,stationName);
        }
        else{//precondition for addBike is met
            tSystem.addBike(bikeName,stationName);
            System.out.printf(ADD_REPLY,stationName,bikeName);
        }
    }
    /**
     * Reads in the desired stationName and capacity for a new Station from the user.
     * Prints out appropriate error messages if the user attempts to add a Station that
     * already exists, or if they try to add a station with an invalid capacity.
     * If all conditions are met, the new Station is added to the TransportSystem.
     * @param in: Open and non-null Scanner
     * @param tSystem: Non-null TransportSystem
     * @pre Scanner is open and initialized
     */
    private static void runInstallCommand(Scanner in, TransportSystem tSystem){
        String stationName = in.next();
        int stationCapacity = in.nextInt();
        if(tSystem.hasStation(stationName)){
            System.out.printf(STATION_ALREADY_EXISTS,stationName);
        }
        else if(stationCapacity < 1){
            System.out.printf(INVALID_CAPACITY,stationName,stationCapacity);
        }
        else{ //precondition for addStation is met
            tSystem.addStation(stationName,stationCapacity);
            System.out.printf(INSTALL_REPLY,stationName,stationCapacity);
        }
    }
    /**
     * Runs the command interpreter for the program. Will continue to accept commands
     * until the user calls the 'exit' command. (Commands are case-sensitive)
     * @param in open and non-null scanner.
     */
    private static void runCommandInterpreter(Scanner in, TransportSystem transportSystem){
        String command = in.next();
        do{
            switch (command) {
                case (REGISTER_CMD) -> runRegisterCommand(in, transportSystem);
                case (INSTALL_CMD) -> runInstallCommand(in, transportSystem);
                case (ADD_CMD) -> runAddCommand(in,transportSystem);
                case (PICKUP_CMD) -> runPickupCommand(in, transportSystem);
                case (RETURN_CMD) -> runReturnCommand(in, transportSystem);
                case (STATION_CMD) -> runStationCommand(in, transportSystem);
                case (TOP_CMD) -> runTopCommand(transportSystem);
                case (PAY_CMD) -> runPayCommand(in,transportSystem);
                default -> runInvalidCommand();
            }
            in.nextLine();
            command = in.next();
        }while(!command.equals(EXIT_CMD));
        System.out.print(EXIT_REPLY);
    }

    /**
     * Called when the user inputs an invalid command to the command interpreter.
     * Prints out the error message, then allows the user to continue using the
     * program.
     */
    private static void runInvalidCommand(){
        System.out.print(INVALID_CMD_REPLY);
    }

    /**
     * Formats the balance getting printed to the user from an int representing cents to a double representing euros
     * @param cents not null
     * @return double representing euros
     */

    private static double centsToEuros(int cents) {
        return cents / CENTS_IN_EURO;

    }


    /**
     * Called when the user inputs the register command, a username and a balance.
     * prints the USER_ALREADY_REGISTERED if the username already belongs to a registered user
     * Prints the REGISTER_REPLY string if the username isn't already taken and calls adduser on the transport system
     * @param in open and not null
     * @param transportSystem not null
     */

    private static void runRegisterCommand(Scanner in, TransportSystem transportSystem) {
        String username = in.next();
        int balance = in.nextInt();
        if (transportSystem.userAlreadyExists(username)) {
            System.out.printf(USER_ALREADY_REGISTERED, username);
        } else {
            transportSystem.addUser(username, balance);
            System.out.printf(REGISTER_REPLY, username, Math.max(0.00,
                    centsToEuros(transportSystem.getUserBalance(username))));
        }
    }

    /**
     * called when the pickup command is typed in, used to pick up a bike and start using it
     * prints the PICKUPREPLY string with the bike Id of the picked up bike when successful
     * @param in not null not closed
     * @param transportSystem not null
     */
    private static void runPickupCommand(Scanner in, TransportSystem transportSystem) {
        String username = in.next();
        String stationName = in.next();
        int timestamp = in.nextInt();
        if(!transportSystem.userAlreadyExists(username)) {
            System.out.printf(USER_NOT_REGISTERED, username);
        }
        else if (transportSystem.userRiding(username)) {
            System.out.printf(USER_ALREADY_RIDING, username);
        }
        else if(!transportSystem.hasStation(stationName)) {
            System.out.printf(STATION_NOT_FOUND, stationName);
        }
        else if(!transportSystem.hasEnoughToride(username)) {
            System.out.printf(INSUFFICIENT_BALANCE);
        }
        else if (!transportSystem.hasRidableBike(stationName)) {
            System.out.printf(NO_BIKE_AVAILABLE);
        }
        else {
            transportSystem.pickUp(username, stationName, timestamp);
            System.out.printf(PICKUP_REPLY, transportSystem.getPickUpBikeId());
        }

    }

    /**
     * Executes the Return Command which returns a bike to the selected station
     * @param in not null and open
     * @param transportSystem not null
     */
    private static void runReturnCommand(Scanner in, TransportSystem transportSystem) {
        String username = in.next();
        String station = in.next();
        int timestamp = in.nextInt();
        if(!transportSystem.userAlreadyExists(username)) {
            System.out.printf(USER_NOT_REGISTERED, username);
        }
        else if(!transportSystem.hasStation(station)) {
            System.out.printf(STATION_NOT_FOUND, station);
        }
        else if(!transportSystem.userRiding(username)) {
            System.out.printf(USER_NOT_RIDING, username);
        }
        else if(transportSystem.stationIsFull(station)) {
            System.out.printf(STATION_FULL, station);
        }
        else {
            transportSystem.returnBike(username, station, timestamp);
            System.out.printf(RETURN_REPLY, centsToEuros(transportSystem.getLastTripCost()));
        }

    }
    /**
     * Runs the command interpreter for the program. Will continue to accept commands
     * until the user calls the 'exit' command. (Commands are case-sensitive)
     * @param in open and non-null scanner.
     */
    private static void runCommandInterpreter(Scanner in, TransportSystem transportSystem){
        String command = in.next();
        do{
            switch (command) {
                case (REGISTER_CMD) -> runRegisterCommand(in, transportSystem);
                case (INSTALL_CMD) -> runInstallCommand(in, transportSystem);
                case (ADD_CMD) -> runAddCommand(in,transportSystem);
                case (PICKUP_CMD) -> runPickupCommand(in, transportSystem);
                case (RETURN_CMD) -> runReturnCommand(in, transportSystem);
                default -> runInvalidCommand();
            }
            in.nextLine();
            command = in.next();
        }while(!command.equals(EXIT_CMD));
        System.out.printf(EXIT_REPLY);
     * Reads in the name of Station the user wants to check. Prints out the appropriate
     * error messages if the user attempts to check a Station that doesn't exist or a
     * Station that is empty.
     * If all conditions are met, the Station's capacity and amount of Bikes docked are
     * shown and each Bike docked is listed with their name and battery %.
     * @param in: Open and non-null Scanner
     * @param tSystem: non-null TransportSystem
     */
    private static void runStationCommand(Scanner in, TransportSystem tSystem){
        String stationName = in.next();
        int givenTime = in.nextInt();
        if(!tSystem.hasStation(stationName)){
            System.out.printf(STATION_NOT_FOUND, stationName);
        }
        else if(tSystem.stationIsEmpty(stationName)){
            System.out.printf(STATION_HAS_NO_BIKES, stationName);
        }
        else{//preconditions for getStationDockedAmount and getBikeIterator met
            tSystem.updateTime(givenTime);
            int capacity = tSystem.getStationCapacity(stationName);
            int dockedAmount = tSystem.getStationDockedAmount(stationName);
            BikeIterator it = tSystem.getBikeIterator(stationName);
            System.out.printf(STATION_REPLY,stationName,dockedAmount,capacity);
            while(it.hasNext()){
                Bike tempBike = it.next();
                System.out.printf(BIKE_LIST_FORMAT,tempBike.getId(),tempBike.getBattery());
            }
        }
    }

    /**
     * Reads in the name of the User account to add money to and the value of money to
     * be added. Prints out the appropriate error messages if the User does not exist
     * or if the amount to be paid is invalid.
     * If all conditions are met, the balance is added to the account.
     * @param in: Open and non-null Scanner
     * @param tSystem: non-null TransportSystem
     */
    private static void runPayCommand(Scanner in, TransportSystem tSystem){
        String userName = in.next();
        int amountPaid = in.nextInt();
        if(!tSystem.userAlreadyExists(userName)){
            System.out.printf(USER_NOT_REGISTERED, userName);
        }
        else if(amountPaid <= 0){
            System.out.printf(INVALID_AMOUNT,centsToEuros(amountPaid));
        }
        else {//preconditions for payUserAmount are met
            tSystem.addBalanceToUser(userName,amountPaid);
            int newBalance = tSystem.getUserBalance(userName);
            System.out.printf(PAY_REPLY,userName,centsToEuros(newBalance));
        }
    }

    /**
     * Displays all users in the system that have the most amount of trips. Users
     * are listed first by total minutes spent riding, then in alphabetical order
     * if there is a tie.
     * If no trips are registered, displays the appropriate error message.
     * @param tSystem: non-null TransportSystem
     */
    private static void runTopCommand(TransportSystem tSystem){
        if(tSystem.hasTripsInSystem()){
            UserIterator it = tSystem.getUserIterator();
            while(it.hasNext()){
                User tempUser = it.next();
                int trips = tempUser.getNumTrips();
                int minutes = tempUser.getTimeSpentRiding();
                String name = tempUser.getName();
                System.out.printf(TOP_REPLY_FORMAT,name,trips,minutes);
            }
        }
        else{
            System.out.print(NO_TRIPS_REGISTERED);
        }
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        TransportSystem GIRA = new TransportSystem();
        runCommandInterpreter(input, GIRA);
        input.close();
    }
}
