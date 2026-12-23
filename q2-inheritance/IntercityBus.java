// John Fofie JNR | 22494580 | Question 2
public class IntercityBus extends Vehicle {
    private int numberOfStops;

    public IntercityBus(String registrationNumber) {
        this(registrationNumber, "Unknown", "Unknown", 0, 0);
    }

    public IntercityBus(String registrationNumber, String make, String model, int year) {
        this(registrationNumber, make, model, year, 0);
    }

    public IntercityBus(String registrationNumber, String make, String model, int year, int numberOfStops) {
        super(registrationNumber, make, model, year);
        this.numberOfStops = numberOfStops;
    }

    public int getNumberOfStops() {
        return numberOfStops;
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
        return distanceKm * 3.50;
    }
}