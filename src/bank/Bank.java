package bank;

import java.util.ArrayList;

public class Bank {
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount acc) {
        accounts.add(acc);
    }

    public BankAccount findByName(String name) {
        for (BankAccount a : accounts) {
            if (a.getHolderName().equalsIgnoreCase(name)) {
                return a;
            } 
        }
        return null;
    }

    public void printAll() {
        for (BankAccount a : accounts) {
            System.out.println(a.summary());
        }
    }

    public void monthEndAll() {
        for (BankAccount a : accounts) {
            a.monthEnd();
        }
    }
}