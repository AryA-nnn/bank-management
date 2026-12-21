package app;

import bank.SavingsAccount;

public class Main {
    public static void main(String[] args) {
        SavingsAccount ram = new SavingsAccount("Ram");

        ram.deposit(1000);
        ram.monthEnd();
        System.out.println("Balance: " + ram.getBalance());
    }
}
