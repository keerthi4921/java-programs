public class Fuel {
    
public class FuelCost {
    public static void main(String[] args) {

        double distance = 200;
        double mileage = 20;
        double fuelPrice = 100;

        double fuelRequired = distance / mileage;

        double totalCost = fuelRequired * fuelPrice;

        System.out.println("Fuel Required: " + fuelRequired + " litres");
        System.out.println("Total Fuel Cost: Rs." + totalCost);
    }
}

}
