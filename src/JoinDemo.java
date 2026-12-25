public class JoinDemo {
    public static void main(String[] args) {

        MyThread1 t=new MyThread1();

        t.start();
        try{
            t.join();
        }
        catch (InterruptedException e){
            System.out.println("Main thread interrupted");
        }

        System.out.println("Main thread finished");
    }
}
class MyThread1 extends Thread{
    @Override
    public void run(){
        for (int i=1;i<=5;i++)
        {
            System.out.println("child : "+i);
        }
    }
}