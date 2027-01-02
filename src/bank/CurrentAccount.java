package bank;

public class CurrentAccount extends BankAccount{
    private static final double FEE = 5;

    public CurrentAccount(String name){
        super(name);
    }


    @Override
    public void monthEnd(){
        try {
            withdraw(FEE);
            System.out.println("Applied fees: "+ FEE);
        }catch (InvalidAmountException | InsufficientFundsException e) {
            System.out.println("The fee couldn't be charged: "+e.getMessage());
        }
    }
    
}