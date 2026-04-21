class BankAccount {
    // Attributes
    int accountNumber;
    String holderName;
    double balance;
    
    // Constructor 
    BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        holderName = name;
        balance = bal;
    }
    
    // Deposit method
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(holderName + " deposited Rs. " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    
    // Withdraw method
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(holderName + " withdrew Rs. " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
    
    // Display balance
    void displayBalance() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println();
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        
        // Create two BankAccount objects 
        BankAccount acc1 = new BankAccount(101, "Ram", 5000);
        BankAccount acc2 = new BankAccount(102, "Sita", 8000);
        
        // Perform operations on account 1
        acc1.deposit(2000);
        acc1.withdraw(1500);
        
        // Perform operations on account 2
        acc2.deposit(1000);
        acc2.withdraw(3000);
        
        // Display final balances
        System.out.println("\n-- Final Balances ---");
        acc1.displayBalance();
        acc2.displayBalance();
    }
}