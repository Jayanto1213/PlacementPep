 class SharedResource {
    private boolean available =false;
    public synchronized void consume(){
        System.out.println("Consumer : Checking resources...");

        while (!available){
            try{
                System.out.println("Consumer : Waiting for resource...");
                wait();
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("Consumer : resource consumed");
        available=false;
    }

    public synchronized void produce(){
        System.out.println("Producer: producing resources...");
        available=true;

        System.out.println("Producer: resource is ready.");
        notify();
    }

}
public class WaitNotifyPractice{
    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread consumer =new Thread(()->{
            resource.consume();
        });

        Thread producer = new Thread(()->{
            try{
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
            resource.produce();
        });

        consumer.start();
        producer.start();
    }
}
