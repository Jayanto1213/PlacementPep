class MessageCheck{
    private boolean messageReady =false;

    public synchronized void readMessage(){
        while (!messageReady){
            try{
                System.out.println("Reader: Waiting for message...");
                wait();
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("Reader: Message received!");
        messageReady=false;
    }

    public synchronized void sendMessage(){
        messageReady=true;
        System.out.println("Sender: Message sent!");
        notify();
    }

}

public class waitNotifyMediumLevel {
    public static void main(String[] args) {

        MessageCheck message =new MessageCheck();

        Thread reader =new Thread(()->{
            message.readMessage();
        });
        Thread sender =new Thread(()->{
            try{
                Thread.sleep(2000);
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            message.sendMessage();
        });

        reader.start();
        sender.start();

        try{
            reader.join();
            sender.join();

        }
        catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println("Main completed");
    }
}
