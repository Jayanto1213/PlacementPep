public class CheckedException {
    public static void main(String[] args) {
        try{
            Thread.sleep(2000);
            System.out.println("hello jay");
        }
        catch(InterruptedException e){
            System.out.println("Thread Interrupted");

        }
    }
}
