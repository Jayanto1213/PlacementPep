public class VolatileFlagPractice {
    public static void main(String[] args) throws InterruptedException{

        TaskRunner  runner = new TaskRunner();

        runner.start();
        Thread.sleep(2000);

        runner.stopTask();


            runner.join();
            System.out.println("Main completed.");

    }
}
class TaskRunner extends Thread{
    volatile boolean running =true;

    public  void run(){
        while(running){

        }
        System.out.println("Task stopped successfully");
    }
    public void stopTask(){
        running =false;
    }

}
