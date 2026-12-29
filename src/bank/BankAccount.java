package bank;

public abstract class BankAccount implements Summarizable {
    private String name;
    private double balance = 0;

    public BankAccount(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public String getHolderName() {
        return name;
    }

    public abstract void monthEnd();

    @Override
    public String summary() {
        return "Account Holder: " + name + " Balance: " + String.format("%.2f", getBalance());
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Cannot deposit " + amount + ": the amount must be positive.");
        } else {
            System.out.println("Amount " + String.format("%.2f",amount) + " deposited successfully to "+ getHolderName());
            balance += amount;
        }
    }

    protected void credit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Cannot withdraw " + amount + ": the amount should be positive.");
            return false;
        } else if (amount > balance) {
            System.out.println("Insufficient Balance you have " + balance + " but tried to withdraw " + amount);
            return false;
        } else {
            System.out.println("Amount " + String.format("%.2f", amount) + " withdrawn successfully from " + getHolderName());
            balance -= amount;
            return true;
        }
    }
}