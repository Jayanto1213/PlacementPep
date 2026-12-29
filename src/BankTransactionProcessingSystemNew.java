import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class BankTransactionProcessingSystemNew {
    public static void main(String[] args) throws Exception{

        SBIAccount account =new SBIAccount(10000);

        ExecutorService executorService= Executors.newFixedThreadPool(3);

        Runnable customer1 =()->{
            account.withdraw(2000);
        };
        Runnable customer2 =()->{
            try{
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            account.deposit(3000);
        };
        Runnable customer3 =()->{
            try{
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            account.withdraw(4000);
        };

        executorService.execute(customer1);
        executorService.execute(customer2);
        executorService.execute(customer3);

        executorService.shutdown();
        executorService.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Final balance : "+account.getBalance());
        System.out.println("Successful transaction Count : "+account.getTransactionCount());


    }
}

class SBIAccount{
    private int balance;
    private AtomicInteger transactionCount =new AtomicInteger(0);

    public SBIAccount(int balance){
        this.balance=balance;
    }

    public synchronized void deposit(int amount){
        balance=balance+amount;
        transactionCount.getAndIncrement();
        System.out.println("Deposit amount : "+amount);
    }

    public synchronized void withdraw(int amount){
        if (balance>=amount){
            balance=balance-amount;
            transactionCount.getAndIncrement();
            System.out.println("Withdrawal amount : "+amount);
        }
        else {
            System.out.println("INSUFFICIENT BALANCE");
        }
    }

    public synchronized int getBalance(){
        return balance;
    }

    public int getTransactionCount(){
        return transactionCount.get();
    }
}
