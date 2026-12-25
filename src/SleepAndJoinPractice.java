public class SleepAndJoinPractice {
    public static void main(String[] args) {

        Downloadthread t =new Downloadthread();
        t.start();
        try{
            t.join();

            System.out.println("Opening download files");
        }
        catch (InterruptedException e)
        {
            System.out.println("Error opening files");
        }

    }
}
class Downloadthread extends Thread{
    @Override
    public void run(){
        System.out.println("Download started");

        for (int i=1;i<=3;i++){
            System.out.println("Downloading...");

            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){
                System.out.println("Error downloading file");
            }
        }

        System.out.println("Download completed.");
    }
}
