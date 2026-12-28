import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class BankTransactionProcessingSystem {
    public static void main(String[] args)throws Exception {

        HDFCaccount account =new HDFCaccount();
        Runnable customer1 =()->{

            account.withdraw(2000);
        };
        Runnable customer2 =()->{
            try{
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            account.deposit(3000);
        };
        Runnable customer3 =()->{
            try{
                Thread.sleep(3000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            account.withdraw(4000);
        };

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.execute(customer1);
        executor.execute(customer2);
        executor.execute(customer3);

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("Final BAlance : "+account.getBalance());
        System.out.println("Successful Transactions : " + account.getTransactionCount());



    }
}

class HDFCaccount{
    private AtomicInteger counter =new AtomicInteger(0);
    private  int balance = 10000;


    public synchronized void withdraw(int amount){
        if (balance>=amount){
            balance=balance-amount;
            counter.getAndIncrement();
            System.out.println("Withdraw amount : "+amount);
        }
        else {
            System.out.println("Insufficient balance.");
        }


    }
    public synchronized void deposit(int amount){
        balance=balance+amount;
        counter.getAndIncrement();
        System.out.println("Deposit amount : "+amount);

    }
    public synchronized int getBalance(){
        return balance;
    }

    public int getTransactionCount(){
        return counter.get();
    }
}
