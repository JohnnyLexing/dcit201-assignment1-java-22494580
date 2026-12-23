// John Fofie JNR | 22494580 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GT-1001-24"),
            new Taxi("TX-2002-24"),
            new IntercityBus("IC-3003-24"),
            new VipBus("VIP-4004-24")
        };

        double distanceKm = 20.0;
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
            System.out.println("Registration: " + vehicle.getRegistrationNumber());
            System.out.printf("Fare for %.1f km: GHS %.2f%n",
                distanceKm, vehicle.calculateFare(distanceKm));
        }
    }
}