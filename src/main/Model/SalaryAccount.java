package model;

public class SalaryAccount extends Account {
    private double overdraftLimit;
    private double overdraftUsed;
    
    public SalaryAccount(String accountNumber, String accountHolderName, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolderName, initialBalance, "Salary");
        this.overdraftLimit = overdraftLimit;
        this.overdraftUsed = 0;
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount);
            } else {
                double overdraftNeeded = amount - balance;
                if (overdraftNeeded <= (overdraftLimit - overdraftUsed)) {
                    overdraftUsed += overdraftNeeded;
                    balance = 0;
                    System.out.println("Withdrawn: $" + amount + " (including overdraft: $" + overdraftNeeded + ")");
                    System.out.println("Overdraft used: $" + overdraftUsed + "/" + overdraftLimit);
                } else {
                    System.out.println("Insufficient balance and overdraft limit exceeded!");
                }
            }
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }
    
    // Method to get available balance including overdraft
    public double getAvailableBalance() {
        return balance + (overdraftLimit - overdraftUsed);
    }
    
    // Getters for overdraft
    public double getOverdraftLimit() {
        return overdraftLimit;
    }
    
    public double getOverdraftUsed() {
        return overdraftUsed;
    }
}