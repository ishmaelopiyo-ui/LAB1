abstract class Vehicle {
    String brand;
    String color;
    int year;

    public Vehicle(String brand, String color, int year) {
        this.brand = brand;
        this.color = color;
        this.year = year;
    }

    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();
}
