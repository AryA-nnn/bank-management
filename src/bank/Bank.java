package bank;

import java.util.HashMap;

public class Bank {
    private HashMap<String, BankAccount> accounts = new HashMap<>();

    public boolean addAccount(BankAccount acc) {
        String key = acc.getHolderName().toLowerCase();
        if(accounts.containsKey(key)){
            System.out.println(key + "already exists");
            return false;
        }
        accounts.put(key , acc);
        return true;
    }

    public BankAccount findByName(String name) {
        return accounts.get(name.toLowerCase());
    }

    public void printAll() {
        for (BankAccount a : accounts.values()) {
            System.out.println(a.summary());
        }
    }

    public void monthEndAll() {
        for (BankAccount a : accounts.values()) {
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

    public void openCurrent(String name){
        if (findByName(name) != null){
            System.out.println("Account name "+name+" already exists");
        } else {
            addAccount(new CurrentAccount(name));
             System.out.println("Current account "+name+" created successfully!");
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
                to.deposit(amount);
                System.out.println("Amount " + String.format("%.2f",amount) +" deposited successfully to "+ toName + "'s account from " + fromName);
            } else{
                System.out.println("The transfer was cancelled");
                return false;
            } 

        } return true;
    }
}