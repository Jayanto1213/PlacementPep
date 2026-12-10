public class BankingSystem {
    public static void main(String[] args) {
        SavingsAccount s1= new SavingsAccount(12345,"Tanu Kumari",45000.45);
        SavingsAccount s2= new SavingsAccount(2345,"Jay Mahato",87000.50);

        s1.display();
        s1.calculateInterest();

        s2.display();
        s2.calculateInterest();

        System.out.println("Total Account : "+Account.getTotalAccount());

    }
}
abstract class Account{
    private final int accountNumber;
    private String holderName;
    private double balance;

    private static int totalAccount=0;
    Account(int accountNumber,String holderName,double balance){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance=balance;

        totalAccount++;
    }
    public int getAccountNumber(){
    return accountNumber;
    }
    public String getHolderName(){
        return holderName;
    }
    public double getBalance(){
        return balance;
    }
    public static int getTotalAccount(){
        return totalAccount;
    }

    public void display(){
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Holder Name : "+holderName);
        System.out.println("Balance : "+balance);


    }
    abstract void calculateInterest();
}
class SavingsAccount extends Account{

    SavingsAccount(int accountNumber, String holderName,double balance){
        super(accountNumber,holderName,balance);
    }
    double interest;
    @Override
    public void calculateInterest(){
        interest = getBalance()*0.05;
        System.out.println("Annual Interest : "+interest);

        System.out.println();



    }
}
