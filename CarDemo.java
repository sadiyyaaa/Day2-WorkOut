
    // Step 1: Create Car class
class Car {

    // Private variable (data hiding)
    private double speed;

    // Setter method with validation
    public void setSpeed(double speed) {
        if (speed >= 0) {
            this.speed = speed;
        } else {
            System.out.println("Speed cannot be negative!");
        }
    }

    // Getter method
    public double getSpeed() {
        return speed;
    }
}

// Main class
public class CarDemo {

    public static void main(String[] args) {

        // Step 2: Create object
        Car c1 = new Car();

        // Step 3: Set speed
        c1.setSpeed(80);
        System.out.println("Car Speed: " + c1.getSpeed());

        // Step 4: Try setting negative speed
        c1.setSpeed(-50);
        System.out.println("Car Speed: " + c1.getSpeed());
    }
}
    

