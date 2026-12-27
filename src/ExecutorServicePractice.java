import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServicePractice {
    public static void main(String[] args) {
        ExecutorService executor= Executors.newFixedThreadPool(2);

        for (int i=1;i<=5;i++){
            int task=i;
            executor.execute(()->{
            System.out.println("Task "+task+" running on "+Thread.currentThread().getName());
            try{
                Thread.sleep(1000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            });
        }
        executor.shutdown();
    }
}
