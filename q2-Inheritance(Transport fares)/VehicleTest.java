public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GR-1234-24", 15, 5.00, "Tema - Circle");
        vehicles[1] = new Taxi("GW-5678-23", 10.00, true);
        vehicles[2] = new IntercityBus("GT-9012-22", 45, 25.00, "STC");
        vehicles[3] = new VipBus("GE-3456-25", 32, 40.00, "VIP Jeoun", true);

        double distance = 20.0;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", distance, v.calculateFare(distance));
        }
    }
}
