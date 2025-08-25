package Assignment_02;

public class Q2_Car {
    // Variable (field)
    private String make;
    private String model;
    private int year;

    // Constructor
    public Q2_Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Method
    public void displayInfo() {
        System.out.println("Car Make: " + make);
        System.out.println("Car Model: " + model);
        System.out.println("Car Year: " + year);
    }

    // Main method to test the class
    public static void main(String[] args) {
        Q2_Car car = new Q2_Car("Toyota", "Camry", 2020);
        car.displayInfo(); // Output: Car Make: Toyota, Car Model: Camry, Car Year: 2020
    }
}
