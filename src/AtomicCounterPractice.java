import java.util.concurrent.atomic.AtomicInteger;

public class AtomicCounterPractice {
    static AtomicInteger count =new AtomicInteger(0);

    public static void main(String[] args)throws InterruptedException {
        Thread t1 =new Thread(()->{
            for (int i=0;i<5000;i++){
                count.incrementAndGet();
            }
        });
        Thread t2 =new Thread(()->{
            for (int i=0;i<5000;i++){
                count.getAndIncrement();
            }
        });
        Thread t3 =new Thread(()->{
            for (int i=0;i<5000;i++){
                count.incrementAndGet();
            }
        });

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Final count: "+count.get());
    }
}
