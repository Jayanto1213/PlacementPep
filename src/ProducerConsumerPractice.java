import java.util.LinkedList;
import java.util.Queue;

class SharedBuffer{
    private Queue<Integer> buffer= new LinkedList<>();
    private final int cpacity =2;

    public synchronized void produce(int item)throws InterruptedException{
        while(buffer.size()==cpacity){
            System.out.println("Buffer full. Producer wait...");
            wait();
        }
        buffer.add(item);
        System.out.println("Produced "+item);
        notifyAll();

    }
    public synchronized void comsume()throws InterruptedException{
        while (buffer.isEmpty()){
            System.out.println("buffer empty. customer waiting");
            wait();
        }
        int item= buffer.poll();
        System.out.println("Consumed "+item);
        notifyAll();
    }
}

public class ProducerConsumerPractice {
    public static void main(String[] args) {

        SharedBuffer buffer =new SharedBuffer();

        Thread producer = new Thread(()->{
            try{for (int i=1;i<=5;i++){
                buffer.produce(i);
                Thread.sleep(500);
            }
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });
        Thread consumer =new Thread(()->{
            try{
                for (int i =1;i<=5;i++){
                    buffer.comsume();
                    Thread.sleep(1000);
                }
            }
            catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }

        });

        producer.start();
        consumer.start();

    }
}
