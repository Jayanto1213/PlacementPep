public class RaceConditionDemo {
    public static void main(String[] args) {

        Counter counter =new Counter();

        Thread t1 =new Thread(()-> {
            for (int i =1;i<=100000;i++){
                counter.increment();
            }
        });

        Thread t2 =new Thread(()->{
            for (int i=1;i<=100000;i++){
                counter.increment();
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();

            System.out.println("Final count : " + counter.count);

        }
        catch (InterruptedException e)
        {
            System.out.println("error ");
        }
    }
}
class Counter{
    int count =0;
    public synchronized void increment(){
        count++;
    }
}
