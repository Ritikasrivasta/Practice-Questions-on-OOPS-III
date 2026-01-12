// Abstract parent class
abstract class Vehicle {
    private String make;
    private String model;
    private int year;

    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public abstract void drive();

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }
}

// Child class Car
class Car extends Vehicle {
    private int numDoors;

    public Car(String make, String model, int year, int numDoors) {
        super(make, model, year);
        this.numDoors = numDoors;
    }

    @Override
    public void drive() {
        System.out.println("Driving car...");
    }

    public int getNumDoors() {
        return numDoors;
    }
}

// Child class Truck
class Truck extends Vehicle {
    private int payloadCapacity;

    public Truck(String make, String model, int year, int payloadCapacity) {
        super(make, model, year);
        this.payloadCapacity = payloadCapacity;
    }

    @Override
    public void drive() {
        System.out.println("Driving truck...");
    }

    public int getPayloadCapacity() {
        return payloadCapacity;
    }
}

// Main class
public class VehicleDemo {
    public static void main(String[] args) {

        // Polymorphism: Vehicle reference
        Vehicle v1 = new Car("Toyota", "Corolla", 2022, 4);
        Vehicle v2 = new Truck("Tata", "Ace", 2021, 1200);

        // Calling overridden methods
        v1.drive();
        System.out.println("Make: " + v1.getMake());
        System.out.println("Model: " + v1.getModel());
        System.out.println("Year: " + v1.getYear());
        System.out.println("Doors: " + ((Car) v1).getNumDoors());
        System.out.println();

        v2.drive();
        System.out.println("Make: " + v2.getMake());
        System.out.println("Model: " + v2.getModel());
        System.out.println("Year: " + v2.getYear());
        System.out.println("Payload Capacity: " + ((Truck) v2).getPayloadCapacity());
    }
}
