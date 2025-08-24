package Assignment_02;

public class Q4_advanced_variable_with_constructor_PERSON {
    // Variable (class property)
    String name;

    // Default constructor
    public Q4_advanced_variable_with_constructor_PERSON() {
        name = "Unknown";
    }

    // Constructor with parameter
    public Q4_advanced_variable_with_constructor_PERSON(String personName) {
        name = personName;
    }

    // Method to display the name
    public void displayName() {
        System.out.println("Name: " + name);
    }

    // Main method to run the program
    public static void main(String[] args) {
        // Creating object using default constructor
        Q4_advanced_variable_with_constructor_PERSON p1 = new Q4_advanced_variable_with_constructor_PERSON();
        System.out.println("Default Constructor:");
        System.out.println("Name is: " + p1.name); // Access variable directly
        p1.displayName();                         // Call method

        // Creating object using parameterized constructor
        Q4_advanced_variable_with_constructor_PERSON p2 = new Q4_advanced_variable_with_constructor_PERSON("Shurovi");
        System.out.println("\nParameterized Constructor:");
        System.out.println("Name is: " + p2.name); // Access variable directly
        p2.displayName();                         // Call method
    }
}
