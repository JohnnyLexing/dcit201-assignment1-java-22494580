// John Fofie JNR | 22494580 | Question 2
public class Vehicle {
    protected String registrationNumber;
    protected String make;
    protected String model;
    protected int year;

    public Vehicle(String registrationNumber) {
        this(registrationNumber, "Unknown", "Unknown", 0);
    }

    public Vehicle(String registrationNumber, String make, String model, int year) {
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double calculateFare(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative");
        }
        return 0.0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + registrationNumber;
    }
}