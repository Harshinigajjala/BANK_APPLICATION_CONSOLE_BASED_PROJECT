package model;

public class SavingsAccount extends Account {
    private static final double MINIMUM_BALANCE = 100.0;
    private static final double WITHDRAWAL_LIMIT = 10000.0;
    
    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance) {
        super(accountNumber, accountHolderName, initialBalance, "Savings");
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount > WITHDRAWAL_LIMIT) {
                System.out.println("Withdrawal limit exceeded! Maximum limit: $" + WITHDRAWAL_LIMIT);
            } else if (balance - amount < MINIMUM_BALANCE) {
                System.out.println("Insufficient balance! Minimum balance must be $" + MINIMUM_BALANCE);
            } else {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount);
            }
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }
    
    // Additional method for savings account
    public void addInterest(double interestRate) {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest added: $" + interest);
    }
}