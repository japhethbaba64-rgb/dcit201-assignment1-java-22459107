// Name: Ayitey Japhet | Student ID: 22459107 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-1000-24", 5, 5.0),
            new Trotro("GR-1234-24", 15, 3.0, "Madina - Circle"),
            new Taxi("GT-5678-23", 8.0, true),
            new Taxi("GT-9999-23", 8.0, false),
            new IntercityBus("AS-4321-22", 45, 20.0, "STC"),
            new VipBus("GW-8765-25", 40, 30.0, "VIP Jeoun", true)
        };
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
