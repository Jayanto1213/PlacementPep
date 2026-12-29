
import java.util.concurrent.*;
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

        System.out.println("Final Balance : "+account.getBalance());
        System.out.println("Successful Transactions : " + account.getTransactionCount());

        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Callable<Integer> task=()->{
            int balance = account.getBalance();
            System.out.println("Generating bank report...");
            Thread.sleep(5000);
            if(balance<0){
                throw new IllegalArgumentException("Negative balance not allowed");
            }
            return balance;
        };

        Future<Integer> future =executorService.submit(task);

        Thread.sleep(1000);

//        future.cancel(true);

//        System.out.println("Report cancelled: " + future.isCancelled());
//        System.out.println("Task completed: " + future.isDone());

        try{
//            System.out.println("Account balance: "+future.get());
            System.out.println("Account Balance : "+future.get(2, TimeUnit.SECONDS));
        }
        catch (ExecutionException e){
            System.out.println("Balance calculation failed!");
            System.out.println("Reason : "+e.getCause());
        }
        catch (TimeoutException e){
            System.out.println("Report generation timeout!!");

            future.cancel(true);
            System.out.println("Report cancelled: " + future.isCancelled());
        }
        catch (CancellationException e) {
            System.out.println("Report was cancelled successfully!");
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        executorService.shutdown();



    }
}

class HDFCaccount{
    private AtomicInteger counter =new AtomicInteger(0);
    private  int balance = -10000;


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
