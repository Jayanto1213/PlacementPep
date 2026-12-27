import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceprogram {
    public static void main(String[] args) {
        // Create a thread pool with 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit 6 tasks
        for (int i = 1; i <= 6; i++) {

            int taskId = i;

            executor.execute(() -> {
                System.out.println("Task " + taskId + " running on " + Thread.currentThread().getName());
            });
        }

        // Stop accepting new tasks
        executor.shutdown();
    }
}
