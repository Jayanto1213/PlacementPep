public class SynchronizedBlocks {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 50000; i++) {
                Counter1.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 50000; i++) {
                Counter1.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(Counter1.count);

    }
}
    class Counter1 {

        static int count = 0;

        public static synchronized void increment() {
            count++;
        }
    }
