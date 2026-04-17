interface Automobile {
    int getNumDoors();
    String getFuelType();
    void honk();
    void refuel();
}

class Motorcycle extends Vehicle {
    boolean hasSidecar;

    public Motorcycle(String brand, String color, int year, boolean hasSidecar) {
        super(brand, color, year);
        this.hasSidecar = hasSidecar;
    }

    public void accelerate() {
        System.out.println("Motorcycle is accelerating");
    }

    public void stop() {
        System.out.println("Motorcycle has stopped");
    }

    public void gas() {
        System.out.println("Motorcycle uses petrol");
    }
}

class Bus extends Vehicle {
    int passengerCapacity;

    public Bus(String brand, String color, int year, int passengerCapacity) {
        super(brand, color, year);
        this.passengerCapacity = passengerCapacity;
    }

    public void accelerate() {
        System.out.println("Bus is accelerating");
    }

    public void stop() {
        System.out.println("Bus has stopped");
    }

    public void gas() {
        System.out.println("Bus uses diesel");
    }
}

class Sedan extends Vehicle implements Automobile {
    int numDoors;
    String fuelType;

    public Sedan(String brand, String color, int year, int numDoors, String fuelType) {
        super(brand, color, year);
        this.numDoors = numDoors;
        this.fuelType = fuelType;
    }

    public void accelerate() {
        System.out.println("Sedan is accelerating");
    }

    public void accelerate(int speed) {
        System.out.println("Sedan is accelerating to " + speed + " km/h");
    }

    public void accelerate(int speed, String mode) {
        System.out.println("Sedan is accelerating to " + speed + " km/h in " + mode + " mode");
    }

    public void stop() {
        System.out.println("Sedan has stopped");
    }

    public void gas() {
        System.out.println("Sedan uses " + fuelType);
    }

    public int getNumDoors() { return numDoors; }

    public String getFuelType() { return fuelType; }

    public void honk() {
        System.out.println("Sedan: beep beep!");
    }

    public void refuel() {
        System.out.println("Sedan is refueling");
    }
}

class SportsCar extends Vehicle implements Automobile {
    int numDoors;
    String fuelType;
    int horsepower;

    public SportsCar(String brand, String color, int year, int numDoors, String fuelType, int horsepower) {
        super(brand, color, year);
        this.numDoors = numDoors;
        this.fuelType = fuelType;
        this.horsepower = horsepower;
    }

    public void accelerate() {
        System.out.println("Sportscar is accelerating with " + horsepower + " horsepower");
    }

    public void stop() {
        System.out.println("Sportscar has stopped");
    }

    public void gas() {
        System.out.println("Sportscar uses " + fuelType);
    }

    public int getNumDoors() { return numDoors; }

    public String getFuelType() { return fuelType; }

    public void honk() {
        System.out.println("Sportscar: VROOM!");
    }

    public void refuel() {
        System.out.println("Sportscar is refueling");
    }
}

public class Main {
    public static void main(String[] args) {

        Sedan sedan = new Sedan("Toyota", "Silver", 2022, 4, "Petrol");

        System.out.println("Method Overriding");
        Vehicle v1 = new Sedan("Honda", "Blue", 2021, 4, "Petrol");
        Vehicle v2 = new SportsCar("Ferrari", "Red", 2023, 2, "Premium", 710);

        v1.accelerate();
        v2.accelerate();

        System.out.println("Method Overloading");
        sedan.accelerate();
        sedan.accelerate(120);
        sedan.accelerate(180, "Sport");

        sedan.stop();
        sedan.gas();
        sedan.honk();
        sedan.refuel();
        System.out.println("Doors: " + sedan.getNumDoors());
        System.out.println("Fuel: " + sedan.getFuelType());
    }
}