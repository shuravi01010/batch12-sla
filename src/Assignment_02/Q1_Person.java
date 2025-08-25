package Assignment_02;

public class Q1_Person {
    // Variable (field)
    private String name;

    // Constructor
    public Q1_Person(String name) {
        this.name = name;
    }

    // Method
    public void sayHello() {
        System.out.println("Hello, my name is " + name + "!");
    }

    // Main method to test the class
    public static void main(String[] args) {
        Q1_Person person = new Q1_Person("Shurovi");
        person.sayHello(); // Output: Hello, my name is Shurovi!
    }
}
