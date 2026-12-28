import java.util.concurrent.*;

public class FutureExceptionPractice {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            int balance = 10000;
            int customers = 0;

            return balance / customers;
        };

        Future<Integer> future = executor.submit(task);

        try {
            int result = future.get();
            System.out.println("Result: " + result);
        }
        catch (ExecutionException e) {
            System.out.println("Transaction calculation failed!");
            System.out.println("Reason: " + e.getCause());
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted!");
        }
        finally {
            executor.shutdown();
        }
    }
}