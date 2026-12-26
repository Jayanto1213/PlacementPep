public class VolatileDemo {
    public static void main(String[] args) throws InterruptedException {
        Worker work =new Worker();

        work.start();

        Thread.sleep(1000);
        System.out.println("Stoping worker...");

        work.stopWorker();
        System.out.println();
        work.join();
        System.out.println("Main thread finished");

    }
}

class Worker extends Thread{
    volatile boolean running =true;

    @Override
    public void run(){
        while(running){

        }
        System.out.println("Worker stopped");
    }
    public void stopWorker(){
        running =false;
    }
}
