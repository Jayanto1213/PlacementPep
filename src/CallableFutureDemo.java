import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFutureDemo {
    public static void main(String[] args)throws Exception {
        ExecutorService executorService= Executors.newFixedThreadPool(2);

        Callable<Integer> task =()->{
            System.out.println("Calculating on " +
                    Thread.currentThread().getName());
            Thread.sleep(2000);
            return 10+20;
        };

        Future<Integer> future =executorService.submit(task);
        System.out.println("task summited");
        Integer result =future.get();
        System.out.println("Result "+result);
        executorService.shutdown();
    }
}
