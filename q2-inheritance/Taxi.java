// John Fofie JNR | 22494580 | Question 2
public class Taxi extends Vehicle {
    public Taxi(String registrationNumber) {
        super(registrationNumber);
    }

    public Taxi(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year);
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
        return distanceKm * 5.00;
    }
}