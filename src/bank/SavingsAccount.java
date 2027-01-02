package bank;

public class SavingsAccount extends BankAccount{
    private final double interestRate = 0.04;
    private static final double MIN_BALANCE = 100;

    public SavingsAccount(String name){
        super(name);
    }

    public void addInterest() {
        double interest = getBalance() * interestRate;
        credit(interest);
        System.out.println("Amount successfully added with interest your balance : " + String.format("%.2f",getBalance())); 
    }

     @Override
    public void monthEnd(){
       addInterest();      
    }

    @Override
    public void withdraw(double amount) throws InvalidAmountException,InsufficientFundsException {
        if ( (getBalance() - amount) < MIN_BALANCE && amount <= getBalance()) {
           throw new InsufficientFundsException ("Cannot withdraw " + amount + " because your balance is " + getBalance() + " and you have to keep a minimum balance of " + MIN_BALANCE);
        } else {
            super.withdraw(amount);
        }
    }
}