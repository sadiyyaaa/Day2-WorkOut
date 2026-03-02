// Step 1: Create BankAccount class
class BankAccount {

    // Data members
    String accountHolder;
    double balance;

    // Method to deposit money
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(amount + " deposited successfully.");
    }

    // Method to withdraw money
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Method to display account details
    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
    }
}

// Main class
public class BankDemo {

    public static void main(String[] args) {

        // Step 2: Create object
        BankAccount acc1 = new BankAccount();

        // Step 3: Assign initial values
        acc1.accountHolder = "Sadiya";
        acc1.balance = 1000;

        // Step 4: Perform transactions
        acc1.displayBalance();
        acc1.deposit(500);
        acc1.withdraw(300);
        acc1.withdraw(1500);  // Trying to withdraw more than balance

        // Step 5: Display final balance
        acc1.displayBalance();
    }
}



    
