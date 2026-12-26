public class DeadLockPractice {
    static final Object lockA =new Object();
    static final Object lockB =new Object();

    public static void main(String[] args) {
        Thread t1= new Thread(()->{
            synchronized (lockA) {
                System.out.println("Thread 1 : Locked A");

                synchronized (lockB){
                    System.out.println("Thread 1 : Locked B");

            }}
        });
            Thread t2 = new Thread(()->{
                synchronized (lockA) {
                    System.out.println("Thread 2 : Locked A");
                synchronized (lockB){
                    System.out.println("Thread 2 : Locked B");
                }}
            });

            t1.start();
            t2.start();
    }
}
