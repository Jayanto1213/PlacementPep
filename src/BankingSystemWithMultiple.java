public class BankingSystemWithMultiple {
    public static void main(String[] args) {

        BankAccount1 b1= new SavingsAccount1(101,"Tanu Kumari",187000);
        BankAccount1 b2 = new CurrentAccount1(102,"Jay Mahato",175000);
        BankAccount1 b3 = new SavingsAccount1(103,"Patel",145000);

        b1.displayDetails();
        b1.calculateInterest();

        b2.displayDetails();
        b2.calculateInterest();

        b3.displayDetails();
        b3.calculateInterest();

        System.out.println("Total Accounts : "+BankAccount1.getTotalAccount());

    }
}
abstract class BankAccount1{
    private final int accountNumber;
    private String holderName;
    private double balance;

    private static int totalAccount=0;

    BankAccount1(int accountNumber,String holderName,double balance){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance=balance;

        totalAccount++;
    }

    //using getter
    public int getAccountNumber(){
        return accountNumber;
    }
    public  String getHolderName(){
        return holderName;
    }
    public double getBalance(){
        return balance;
    }
    public static int getTotalAccount(){
        return totalAccount;
    }
    void displayDetails(){
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Holder Name : "+holderName);
        System.out.println("Balance : "+balance);
    }
    abstract void calculateInterest();
}
class SavingsAccount1 extends BankAccount1{
    SavingsAccount1(int accountNumber, String holderName,double balance){
        super(accountNumber,holderName,balance);
    }

    @Override
    public void calculateInterest(){
        double interest;
        interest = getBalance()*0.05;
        System.out.println("Annual Interest : "+interest);
        System.out.println();
    }
}
class CurrentAccount1 extends BankAccount1{
    CurrentAccount1(int accountNumber, String holderName,double balance){
        super(accountNumber,holderName,balance);
    }


    @Override
    public void calculateInterest(){
        double interest;
        interest = getBalance()*0.02;
        System.out.println("Annual Interest : "+interest);
        System.out.println();
    }
}
