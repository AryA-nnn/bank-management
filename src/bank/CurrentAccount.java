package bank;

public class CurrentAccount extends BankAccount{
    private static final double FEE = 5;

    public CurrentAccount(String name){
        super(name);
    }


    @Override
    public void monthEnd(){
        if(withdraw(FEE)){
            System.out.println("Applied fees: "+ FEE);
        
        }
    }
    
}