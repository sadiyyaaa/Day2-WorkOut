
    // Step 1: Create Employee class
class Employee {

    // Private variable (data hiding)
    private double salary;

    // Setter method to set salary
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary must be positive.");
        }
    }

    // Getter method to get salary
    public double getSalary() {
        return salary;
    }
}

// Main class
public class EmployeeDemo {

    public static void main(String[] args) {

        // Step 2: Create object
        Employee emp1 = new Employee();

        // Step 3: Set salary using setter
        emp1.setSalary(50000);

        // Step 4: Get salary using getter
        System.out.println("Employee Salary: " + emp1.getSalary());
    }
}

    

