package controller;

import model.Account;
import model.SavingsAccount;
import model.SalaryAccount;
import java.util.HashMap;
import java.util.Map;

public class BankController {
    private Map<String, Account> accounts;
    
    public BankController() {
        accounts = new HashMap<>();
        initializeSampleData();
    }
    
    private void initializeSampleData() {
        // Create some sample accounts
        SavingsAccount sa1 = new SavingsAccount("SAV001", "John Doe", 5000.0);
        SalaryAccount sla1 = new SalaryAccount("SAL001", "Jane Smith", 3000.0, 2000.0);
        
        accounts.put(sa1.getAccountNumber(), sa1);
        accounts.put(sla1.getAccountNumber(), sla1);
    }
    
    // Create new account
    public Account createAccount(String accountType, String accountNumber, String holderName, double initialBalance, double overdraftLimit) {
        Account newAccount;
        
        switch (accountType.toUpperCase()) {
            case "SAVINGS":
                newAccount = new SavingsAccount(accountNumber, holderName, initialBalance);
                break;
            case "SALARY":
                newAccount = new SalaryAccount(accountNumber, holderName, initialBalance, overdraftLimit);
                break;
            default:
                throw new IllegalArgumentException("Invalid account type");
        }
        
        accounts.put(accountNumber, newAccount);
        return newAccount;
    }
    
    // Find account by account number
    public Account findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    
    // Deposit money
    public boolean deposit(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            account.deposit(amount);
            return true;
        }
        return false;
    }
    
    // Withdraw money
    public boolean withdraw(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            account.withdraw(amount);
            return true;
        }
        return false;
    }
    
    // Check balance
    public double checkBalance(String accountNumber) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            return account.getBalance();
        }
        return -1; // Account not found
    }
    
    // Get all accounts
    public Map<String, Account> getAllAccounts() {
        return new HashMap<>(accounts);
    }
    
    // Display account details
    public String getAccountDetails(String accountNumber) {
        Account account = findAccount(accountNumber);
        if (account != null) {
            return account.toString();
        }
        return "Account not found!";
    }
    
    // Add interest to savings account
    public boolean addInterestToSavings(String accountNumber, double interestRate) {
        Account account = findAccount(accountNumber);
        if (account instanceof SavingsAccount) {
            ((SavingsAccount) account).addInterest(interestRate);
            return true;
        }
        return false;
    }
}