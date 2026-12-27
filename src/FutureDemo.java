import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FutureDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService executorService= Executors.newFixedThreadPool(2);

        Future<?> future =executorService.submit(()->{
            System.out.println("Task started");

            try
            {
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            System.out.println("Task completed");
        });
        System.out.println("Main thread is waiting");

        future.get();

        System.out.println("Main thread continues..");

        executorService.shutdown();
    }
}
