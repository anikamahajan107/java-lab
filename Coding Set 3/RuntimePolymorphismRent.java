public class RuntimePolymorphismRent {
    static class Vehicle {
        double calculateRent(int days) { return days * 1000.0; }
    }
    static class Car extends Vehicle {
        @Override double calculateRent(int days) {
            return super.calculateRent(days) + days * 500.0;
        }
    }
    static class LuxuryCar extends Car {
        @Override double calculateRent(int days) {
            return super.calculateRent(days) + days * 2000.0;
        }
    }
    public static void main(String[] args) {
        Vehicle[] vehicles = { new Vehicle(), new Car(), new LuxuryCar() };
        String[] names = { "Vehicle", "Car", "Luxury car" };
        int days = 3;
        for (int i = 0; i < vehicles.length; i++) {
            System.out.printf("%s rent for %d days: %.2f%n",
                    names[i], days, vehicles[i].calculateRent(days));
        }
    }
}