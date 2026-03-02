
    // Step 1: Create Book class
class Book {

    String title;
    String author;
    double price;

    // Method to display book details
    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("------------------------");
    }
}

// Main class
public class BookDemo {

    public static void main(String[] args) {

        // Step 2: Create first object
        Book b1 = new Book();
        b1.title = "Java Programming";
        b1.author = "James Gosling";
        b1.price = 450.0;

        // Step 3: Create second object
        Book b2 = new Book();
        b2.title = "Data Structures";
        b2.author = "Mark ALLEN Weiss";
        b2.price = 550.0;

        // Step 4: Display details
        b1.displayDetails();
        b2.displayDetails();
    }
}
    

