public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];

        vehicles[0] = new Trotro("GT-1234-24", 15, 2.00, "Circle - Madina");
        vehicles[1] = new Taxi("GR-5678-24", 3.00, true);
        vehicles[2] = new IntercityBus("GW-9012-24", 50, 15.00, "VIP Transport");
        vehicles[3] = new VipBus("GN-3456-24", 40, 20.00, "STC", true);

        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            System.out.println(v.getDetails());
            System.out.println("Fare for 20km: GHS " + v.calculateFare(20));
            System.out.println();
        }
    }
}