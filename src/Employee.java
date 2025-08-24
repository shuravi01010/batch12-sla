public class Employee {
    private int id;
    private String name;
    private double salary;

    // Constructor to initialize fields
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    // Write methods (setters) to update private fields
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        if (salary > 0) {  // simple validation
            this.salary = salary;
        } else {
            System.out.println("Invalid salary amount.");
        }
    }

    // Read methods (getters) to access private fields
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}
