public class BikeIterator {
    private Bike[] bikes;
    private int nextBike;
    public BikeIterator(Bike[] bikes, int bikeSize) {
        this.bikes = bikes;
        nextBike = bikeSize-1;
    }
    public boolean hasNext() {
        return nextBike >= 0;
    }
    public Bike next() {
        return bikes[nextBike--];
    }
}
