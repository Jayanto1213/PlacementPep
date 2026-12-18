class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String message){
        super(message);
    }
}
public class BankAccountDetails {

    static void withdraw(int amount) throws InsufficientBalanceException{
        double balance =5000;
        if(amount>balance){
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        double avlaible=balance-amount;
        System.out.println(avlaible);
    }

    public static void main(String[] args) {
        try{
            withdraw(8000);
        }
        catch(InsufficientBalanceException e){
            System.out.println("Available Balance : ");
            System.out.println(e.getMessage());

        }
        System.out.println("Program executed");
    }
}
