class Result{
    private boolean resultReady =false;

    public synchronized void checkResult(){
        while(!resultReady){
           try
           {
               System.out.println("Student waiting for the result...");
               wait();
           }
           catch (InterruptedException e){
               Thread.currentThread().interrupt();
               return;
           }

        }
        System.out.println("Student received result!");

    }

    public synchronized void announceResult(){
        resultReady=true;
        System.out.println("Teacher announced the result.");
        notifyAll();
    }
}

public class StudentResultSystem {
    public static void main(String[] args) {

        Result result =new Result();

        Thread studentA=new Thread(()->{
            result.checkResult();
        });
        Thread studentB=new Thread(()->{
            result.checkResult();
        });
        Thread studentC=new Thread(()->{
            result.checkResult();
        });

        Thread teacher=new Thread(()->{
            try{
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            result.announceResult();
        });

        studentA.start();
        studentB.start();
        studentC.start();

        teacher.start();

        try{
            studentA.join();
            studentB.join();
            studentC.join();

            teacher.join();

        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
