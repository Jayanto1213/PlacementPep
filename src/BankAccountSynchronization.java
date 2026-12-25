public class BankAccountSynchronization {
    public static void main(String[] args) {

        BankAccountThread accountThread=new BankAccountThread();

        Thread t1=new Thread(()->{
            accountThread.withdraw(7000);
        });
        Thread t2=new Thread(()->{
            accountThread.withdraw(5000);
        });

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();

            System.out.println("Available balance : "+accountThread.balance);

        }
        catch (InterruptedException e){
            System.out.println("Something went wrong!!");
        }

    }
}
class BankAccountThread{
    int balance =10000;

    public synchronized void withdraw(int amount){
        if (amount<=balance){
            int result =balance-amount;
            balance=result;
            System.out.println("Withdrawal amount : "+amount);
            System.out.println("Remaining balance : "+result);
        }
        else {
            System.out.println("Insufficient balance");
        }
    }
}
