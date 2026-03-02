
    // Step 1: Create Laptop class
class Laptop {

    String brand;
    int ram;        // in GB
    double price;

    // Method to display laptop details
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Price: " + price);
    }
}

// Main class
public class LaptopDemo {

    public static void main(String[] args) {

        // Step 2: Create object
        Laptop l1 = new Laptop();

        // Step 3: Assign values
        l1.brand = "HP";
        l1.ram = 16;
        l1.price = 75000;

        // Step 4: Call method
        l1.displayDetails();
    }
}
    

