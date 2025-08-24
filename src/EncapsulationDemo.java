public class EncapsulationDemo {
    public static void main(String[] args) {
        // Create Employee object with initial values
        Employee emp = new Employee(101, "Alice", 50000);

        // Read data using getters
        System.out.println("Employee ID: " + emp.getId());
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: $" + emp.getSalary());

        // Write data using setters
        emp.setName("Alice Johnson");
        emp.setSalary(55000);

        // Attempt to set invalid salary
        emp.setSalary(-1000);  // Will print error message

        // Read updated data
        System.out.println("\nAfter updates:");
        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Salary: $" + emp.getSalary());
    }
}
