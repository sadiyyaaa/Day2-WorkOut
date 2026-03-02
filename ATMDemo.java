
    // Step 1: Create ATM class
class ATM {

    // Private variable
    private double balance;

    // Constructor
    public ATM(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
        }
    }

    // Method to withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Method to check balance
    public double getBalance() {
        return balance;
    }
}

// Main class
public class ATMDemo {

    public static void main(String[] args) {

        // Step 2: Create ATM object
        ATM atm1 = new ATM(1000);

        // Step 3: Check balance
        System.out.println("Initial Balance: " + atm1.getBalance());

        // Step 4: Withdraw money
        atm1.withdraw(500);
        System.out.println("Balance after withdrawal: " + atm1.getBalance());

        // Step 5: Try withdrawing more than balance
        atm1.withdraw(700);
        System.out.println("Final Balance: " + atm1.getBalance());
    }
}
    

