package app;

import java.util.InputMismatchException;
import java.util.Scanner;
import bank.BankAccount;
import bank.SavingsAccount;
import bank.CurrentAccount;
import bank.Bank;
import bank.InsufficientFundsException;
import bank.InvalidAmountException;

public class Main {
    public static int readInt(Scanner sc, String prompt){
        try {
            System.out.print(prompt);
            int num = sc.nextInt();
            return num;
        } catch (InputMismatchException e) {
            System.out.println("Please enter a whole number.");
            sc.next();
            return readInt(sc, prompt);
        }
    }

        public static double readDouble(Scanner sc, String prompt){
        try {
            System.out.print(prompt);
            double num = sc.nextDouble();
            return num;
        } catch (InputMismatchException e) {
            System.out.println("Please enter a valid number.");
            sc.next();
            return readDouble(sc, prompt);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        int choice = 1;
        final int EXIT = 8;
        while (choice != EXIT) {
            System.out.println("******Welcome To NoBank Of India*******");
            System.out.println("******How May I Help You********");
            System.out.println("******1.Show All Accounts********");
            System.out.println("******2.Open A Savings Account*******");
            System.out.println("******3.Open A Current Account*******");
            System.out.println("******4.Deposit*******");
            System.out.println("******5.Withdraw*******");
            System.out.println("******6.Transfer*******");
            System.out.println("******7.Month End*******");
            System.out.println("******8.Exit*******");
            // System.out.println("Enter Your Choice: ");
            choice = readInt(sc,"Enter Your Choice: ");
            switch (choice) {
                case 1:
                    bank.printAll();
                    break;
                case 2:
                    System.out.println("Enter the holder's name for the saving accounts: ");
                    String sname = sc.next();
                    bank.openSavings(sname);
                    break;
                case 3:
                    System.out.println("Enter the holder's name for the currents accounts: ");
                    String cname = sc.next();
                    bank.openCurrent(cname);
                    break;
                case 4:
                    System.out.println("Enter the name of the account you want to deposit:");
                    String dname = sc.next();
                    // System.out.println("Enter the amount you want to deposit: ");
                    double damount = readDouble(sc, "Enter the amount you want to deposit: " );
                    bank.deposit(dname, damount);
                    break;
                case 5:
                    System.out.println("Enter the name of the account you want to withdraw from:");
                    String wname = sc.next();
                    // System.out.println("Enter the amount you want to withdraw:");
                    double wamount = readDouble(sc, "Enter the amount you want to withdraw: ");
                    try {
                    bank.withdraw(wname, wamount);
                    } catch (InvalidAmountException|InsufficientFundsException e){
                        System.out.println("Could not withdraw: "+e.getMessage());                
                    }break;
                case 6:
                    System.out.println("Enter the name of the account you want to withdraw from: ");
                    String tfname = sc.next();
                    System.out.println("Enter the name of the account you want to transfer to: ");
                    String ttname = sc.next();
                    // System.out.println("Enter the amount you want to tranfer: ");
                    double tamount =readDouble(sc, "Enter the amount you want to tranfer: ");
                    bank.transfer(tfname, ttname, tamount);
                    break;
                case 7:
                    bank.monthEndAll();
                    break;
                case EXIT:
                    break;

                default:
                    System.out.println("Invalid option, please choose from the options provided");

            }

        }
        System.out.println("Thank You!!!");

        // bank.openCurrents("yam");
        // bank.deposit("Yam", 1000);
        // bank.withdraw("Yam", 200);
        // bank.deposit("Nobody", 50); // should print a "could not be found" message
        // bank.printAll();
        // bank.openSavings("Eam");
        // bank.openCurrents("Yam");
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
        // System.out.println(foundDam.summary());
        // } else {
        // System.out.println("No account called" + foundDam);
        // }
        // String searchNobody = "Nobody";
        // BankAccount foundNobody = bank.findByName(searchNobody);
        // if (foundNobody != null) {
        // System.out.println(foundNobody.summary());
        // } else {
        // System.out.println("No account called " + searchNobody);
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
