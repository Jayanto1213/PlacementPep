public class MyThreadDemo {
    public static void main(String[] args) {

        Mythread t =new Mythread();
        t.start();

        Mythread t2 =new Mythread();
        t.run();
        System.out.println("Main thread is running");
    }
}
class Mythread extends Thread{
    @Override
    public void run(){
        System.out.println("child thread is running ");

        for (int i= 1;i<5;i++){
            System.out.println("child : "+i);
        }

        System.out.println("running in: "+Thread.currentThread().getName());
    }
}
