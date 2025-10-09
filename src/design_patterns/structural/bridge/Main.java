package design_patterns.structural.bridge;

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle1 = new Car(new Production(), new Assemble());
        vehicle1.manufacture();
        Vehicle vehicle2 = new Bike(new Assemble(), new Maintainance());
        vehicle2.manufacture();
    }
}
