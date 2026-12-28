import java.util.concurrent.*;

public class FutureMethodsPractice {
    public static void main(String[] args)throws Exception {
        ExecutorService exectuor = Executors.newFixedThreadPool(2);

        Future<Integer> future=exectuor.submit(()->{
            Thread.sleep(5000);
            return 500;

        });
        System.out.println("IS task done : "+future.isDone());
        try{
            Integer result =future.get(1, TimeUnit.SECONDS);
            System.out.println("Result : "+result);
        }
        catch (TimeoutException e){
            System.out.println("Task is taking too long!");
        }
        System.out.println("is task done : "+future.isDone());
        future.cancel(true);
        System.out.println("IS cancelled : "+future.isCancelled());

        exectuor.shutdown();
    }
}
