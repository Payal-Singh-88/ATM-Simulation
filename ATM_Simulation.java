import java.util.Scanner;

public class ATM_Simulation {
    // Initial balance
    private static double balance = 1000.0;

    // Method to check balance
    private static void checkBalance() {
        System.out.println("Your Current Balance: ₹" + balance);
    }

    // Method to deposit money
    private static void deposit(Scanner sc) {
        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited ₹" + amount + " successfully!");
            checkBalance();
        } else {
            System.out.println("Invalid amount! Please enter positive value.");
        }
    }

    // Method to withdraw money
    private static void withdraw(Scanner sc) {
        System.out.print("Enter withdraw amount: ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal of ₹" + amount + " successful!");
                checkBalance();
            } else {
                System.out.println("Insufficient balance!");
            }
        } else {
            System.out.println("Invalid amount! Please enter positive value.");
        }
    }

    // Main program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("=== Welcome to ATM System ===");

        do {
            System.out.println("\n------ MENU ------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.println("---------------");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> checkBalance();
                case 2 -> deposit(sc);
                case 3 -> withdraw(sc);
                case 4 -> System.out.println("Thank you for using our ATM!");
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
