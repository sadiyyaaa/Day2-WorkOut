
    // Step 1: Create Product class
class Product {

    // Private variables (data hiding)
    private String productName;
    private double price;

    // Constructor
    public Product(String productName, double price) {
        this.productName = productName;
        this.setPrice(price); // using setter for validation
    }

    // Getter for productName
    public String getProductName() {
        return productName;
    }

    // Setter for productName
    public void setProductName(String productName) {
        this.productName = productName;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Setter for price with validation
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative!");
        }
    }

    // Method to display product details
    public void displayProduct() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }
}

// Main class
public class ProductDemo {

    public static void main(String[] args) {

        // Step 2: Create object using constructor
        Product p1 = new Product("Laptop", 50000);

        // Step 3: Display product details
        p1.displayProduct();

        // Step 4: Modify product using setter
        p1.setPrice(55000);

        System.out.println("\nAfter updating price:");
        p1.displayProduct();
    }
}
    

