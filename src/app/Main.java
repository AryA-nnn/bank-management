package app;

import bank.BankAccount;
import bank.SavingsAccount;
import bank.CurrentAccount;
import bank.Bank;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.openSavings("Eam");
        bank.openCurrents("Yam");
        bank.openCurrents("yam");
        bank.deposit("Yam", 1000);
        bank.withdraw("Yam", 200);
        bank.deposit("Nobody", 50); // should print a "could not be found" message
        bank.printAll();
        bank.openSavings("Eam");
        bank.openCurrents("Yam");
        // SavingsAccount ram = new SavingsAccount("Ram");
        // SavingsAccount dam = new SavingsAccount("Dam");
        // CurrentAccount tam = new CurrentAccount("Tam");

        // ram.deposit(2000);
        // dam.deposit(3000);
        // tam.deposit(4000);
        // bank.addAccount(ram);
        // bank.addAccount(ram);
        // bank.addAccount(dam);
        // bank.addAccount(tam);
        // String searchDam = "Dam";
        // BankAccount foundDam = bank.findByName(searchDam);
        // if (foundDam != null) {
        //     System.out.println(foundDam.summary());
        // } else {
        //     System.out.println("No account called" + foundDam);
        // }
        // String searchNobody = "Nobody";
        // BankAccount foundNobody = bank.findByName(searchNobody);
        // if (foundNobody != null) {
        //     System.out.println(foundNobody.summary());
        // } else {
        //     System.out.println("No account called " + searchNobody);
        // }
        // bank.printAll();
        // bank.monthEndAll();
        // bank.printAll();
        // bank.transfer("Tam", "Ram", 500);
        // bank.transfer("Ram", "Dam", 5000);
        // bank.transfer("Dam", "Ram", 3020);
        // bank.transfer("Dam", "Tam", 40);
        // bank.transfer("Ram", "Nobody", 100);
        // bank.printAll();

    }
}
