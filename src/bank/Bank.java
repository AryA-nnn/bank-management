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

    public void deposit(String name, double amount){
        BankAccount inputName = findByName(name);
        if ( inputName == null){
            System.out.println("Account named "+ name + " could not be found");
        } else {
            inputName.deposit(amount);
        }
    }

    public void withdraw(String name, double amount){
        BankAccount inputName = findByName(name);
        if ( inputName == null){
            System.out.println("Account named "+ name + " could not be found");
        } else {
            inputName.withdraw(amount);
        }
    }

    public void openSavings(String name){
        if (findByName(name) != null){
            System.out.println("Account name "+name+" already exists");
        } else {
            addAccount(new SavingsAccount(name));
            System.out.println("Savings account "+name+" created successfully!");
        }
    }

    public void openCurrents(String name){
        if (findByName(name) != null){
            System.out.println("Account name "+name+" already exists");
        } else {
            addAccount(new CurrentAccount(name));
             System.out.println("Currents account "+name+" created successfully!");
        }
    }

    public boolean transfer(String fromName, String toName, double amount){
        BankAccount from = findByName(fromName);
        BankAccount to = findByName(toName);

        if( from == null){
            System.out.println( fromName + " Not found in the records");
            return false;
        } else if (to == null) {
            System.out.println( toName + " Not found in the records");
            return false;
        } else if ( from == to){
            System.out.println("Both the accounts are the same");
            return false;
        } else {
            if ( from.withdraw(amount)){
                System.out.println("Amount " + amount +" deposited successfully to "+ toName + "'s account from " + fromName);
                to.deposit(amount);
            } else{
                System.out.println("The transfer was cancelled");
                return false;
            } 

        } return true;
    }
}