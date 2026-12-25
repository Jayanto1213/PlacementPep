public class RunnableDemo {
    public static void main(String[] args) {

        MyTask task =new MyTask();
        Thread t = new Thread(task);
        t.start();

        System.out.println("Main thread is running");
    }
}

class MyTask implements Runnable{
    @Override
    public void run(){
        for (int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+" : "+i);
        }
    }
}
