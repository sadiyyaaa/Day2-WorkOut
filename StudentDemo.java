 // Step 1: Create Student class
    class Student {

    // Data members (variables)
    String name;
    int rollNumber;
    double marks;

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }
}

// Main class
public class StudentDemo {

    public static void main(String[] args) {

        // Step 2: Create object of Student class
        Student s1 = new Student();

        // Step 3: Assign values
        s1.name = "sadiya";
        s1.rollNumber = 101;
        s1.marks = 85.5;

        // Step 4: Display details
        s1.displayDetails();
    }
}
    