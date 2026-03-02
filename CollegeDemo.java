
    // Step 1: Create College class
class College {

    // Private variables
    private String collegeName;
    private int totalStudents;

    // Constructor to initialize values
    public College(String collegeName, int totalStudents) {
        this.collegeName = collegeName;
        this.totalStudents = totalStudents;
    }

    // Getter for collegeName
    public String getCollegeName() {
        return collegeName;
    }

    // Getter for totalStudents
    public int getTotalStudents() {
        return totalStudents;
    }
}

// Main class
public class CollegeDemo {

    public static void main(String[] args) {

        // Step 2: Create object using constructor
        College c1 = new College("TCE Engineering College", 1200);

        // Step 3: Access values using getters
        System.out.println("College Name: " + c1.getCollegeName());
        System.out.println("Total Students: " + c1.getTotalStudents());
    }
}
    

