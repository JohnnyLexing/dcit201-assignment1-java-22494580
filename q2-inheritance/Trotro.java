// John Fofie JNR | 22494580 | Question 2
public class Trotro extends Vehicle {
    public Trotro(String registrationNumber) {
        super(registrationNumber);
    }

    public Trotro(String registrationNumber, String make, String model, int year) {
        super(registrationNumber, make, model, year);
    }

    @Override
    public double calculateFare(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
        return distanceKm * 2.50;
    }
}