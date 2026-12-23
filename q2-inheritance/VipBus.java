// John Fofie JNR | 22494580 | Question 2
public class VipBus extends IntercityBus {
    public VipBus(String registrationNumber) {
        super(registrationNumber);
    }

    public VipBus(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year);
    }

    public VipBus(String registrationNumber, String make, String model, int year, int numberOfStops) {
        super(registrationNumber, make, model, year, numberOfStops);
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
        return distanceKm * 6.00;
    }
}