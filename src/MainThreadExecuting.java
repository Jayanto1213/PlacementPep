public class MainThreadExecuting {
    public static void main(String[] args) {

        NumberThread t0 =new NumberThread();

        AlphabetTask task =new AlphabetTask();
        Thread t1=new Thread(task);

        t0.start();
        t1.start();

        System.out.println("Main thread executing");

    }
}
class NumberThread extends Thread{
    @Override
    public void run(){
        for (int i=1;i<=5;i++){
            System.out.println("Numbers : "+i);
        }
    }
}
class AlphabetTask implements Runnable{
    @Override
    public void run(){
        for (char ch ='A';ch<='E';ch++){
            System.out.println("Alphabet : "+ch);
        }
    }
}
