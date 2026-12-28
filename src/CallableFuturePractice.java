import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableFuturePractice {
    public static void main(String[] args) throws Exception{
        ExecutorService executorService= Executors.newFixedThreadPool(2);

        Callable<Integer> task1 = ()->{
            System.out.println("Calculating sum of number 1 to 100 : ");
            int sum =0;
            for (int i=1;i<=100;i++){
                sum =sum+i;

            }
            Thread.sleep(2000);

            return sum;
        };
        Callable<Integer> task2 = ()->{
            System.out.println("Sum of number from 1 to 50 : ");
            int sum =0;
            for (int i=1;i<=50;i++){
                sum =sum+i;

            }
            return sum;

        };

        Future<Integer> future0=executorService.submit(task1);
        Future<Integer> future1=executorService.submit(task2);

        Integer result1 = future0.get();
        Integer result2 = future1.get();

        System.out.println("Result 1: "+result1);
        System.out.println("Result 2: "+result2);

        executorService.shutdown();

    }
}
