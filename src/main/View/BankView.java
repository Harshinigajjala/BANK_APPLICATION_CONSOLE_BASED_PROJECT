package view;

import controller.BankController;
import model.Account;
import java.util.Scanner;

public class BankView {
    private BankController controller;
    private Scanner scanner;
    
    public BankView(BankController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }
    
    public void displayMenu() {
        while (true) {
            System.out.println("\n=== BANK APPLICATION ===");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View Account Details");
            System.out.println("6. Display All Accounts");
            System.out.println("7. Add Interest to Savings Account");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    viewAccountDetails();
                    break;
                case 6:
                    displayAllAccounts();
                    break;
                case 7:
                    addInterest();
                    break;
                case 8:
                    System.out.println("Thank you for using our banking system!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private void createAccount() {
        System.out.println("\n--- Create New Account ---");
        System.out.print("Enter account type (SAVINGS/SALARY): ");
        String type = scanner.nextLine().toUpperCase();
        
        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();
        
        System.out.print("Enter account holder name: ");
        String holderName = scanner.nextLine();
        
        System.out.print("Enter initial balance: $");
        double balance = scanner.nextDouble();
        
        double overdraftLimit = 0;
        if (type.equals("SALARY")) {
            System.out.print("Enter overdraft limit: $");
            overdraftLimit = scanner.nextDouble();
        }
        
        try {
            Account newAccount = controller.createAccount(type, accNumber, holderName, balance, overdraftLimit);
            System.out.println("Account created successfully!");
            System.out.println(newAccount);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void depositMoney() {
        System.out.println("\n--- Deposit Money ---");
        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();
        
        System.out.print("Enter amount to deposit: $");
        double amount = scanner.nextDouble();
        
        if (controller.deposit(accNumber, amount)) {
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Account not found!");
        }
    }
    
    private void withdrawMoney() {
        System.out.println("\n--- Withdraw Money ---");
        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();
        
        System.out.print("Enter amount to withdraw: $");
        double amount = scanner.nextDouble();
        
        if (controller.withdraw(accNumber, amount)) {
            System.out.println("Withdrawal successful!");
        } else {
            System.out.println("Account not found!");
        }
    }
    
    private void checkBalance() {
        System.out.println("\n--- Check Balance ---");
        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();
        
        double balance = controller.checkBalance(accNumber);
        if (balance >= 0) {
            System.out.println("Current Balance: $" + balance);
        } else {
            System.out.println("Account not found!");
        }
    }
    
    private void viewAccountDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.print("Enter account number: ");
        String accNumber = scanner.nextLine();
        
        String details = controller.getAccountDetails(accNumber);
        System.out.println(details);
    }
    
    private void displayAllAccounts() {
        System.out.println("\n--- All Accounts ---");
        var accounts = controller.getAllAccounts();
        
        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
        } else {
            accounts.forEach((accNumber, account) -> {
                System.out.println("Account Number: " + accNumber);
                System.out.println("Holder: " + account.getAccountHolderName());
                System.out.println("Type: " + account.getAccountType());
                System.out.println("Balance: $" + account.getBalance());
                System.out.println("------------------------");
            });
        }
    }
    
    private void addInterest() {
        System.out.println("\n--- Add Interest to Savings Account ---");
        System.out.print("Enter savings account number: ");
        String accNumber = scanner.nextLine();
        
        System.out.print("Enter interest rate (%): ");
        double interestRate = scanner.nextDouble();
        
        if (controller.addInterestToSavings(accNumber, interestRate)) {
            System.out.println("Interest added successfully!");
        } else {
            System.out.println("Account not found or not a savings account!");
        }
    }
}