import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class producerConsumerProblem2 {
    public static void main(String[] args) {

        PCPproblem buffer = new PCPproblem();

        Thread producer= new Thread(()->{
            try{
                for (int i=1;i<=10;i++){
                    buffer.produces(i);
                    Thread.sleep(500);
                }
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer =new Thread(()->{
            try{
                for (int i=1;i<=10;i++){
                    buffer.consumes();
                    Thread.sleep(1000);
                }
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();

        try{
            producer.join();
            consumer.join();

        }
        catch(InterruptedException e)
        {
            e.printStackTrace();
        }
        System.out.println("Order completed");
    }
}
class PCPproblem{
    private Queue<Integer> buffer =new LinkedList<>();

    private int capacity =3;

    public synchronized void produces(int item)throws InterruptedException{
        while (buffer.size()==capacity){
            System.out.println("Producer: Waiting... for empty space.");
            wait();
        }
        buffer.add(item);
        System.out.println("Producer: Baked :"+item);
        notifyAll();
    }

    public synchronized void consumes()throws InterruptedException{
        while (buffer.isEmpty()){
            System.out.println("Consumer: Waiting... for item.");
            wait();
        }
        int item=buffer.poll();
        System.out.println("Order Taken"+item);
        notifyAll();
    }
}
