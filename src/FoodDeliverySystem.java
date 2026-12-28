import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

class FoodOrder{
    private volatile boolean foodready= false;
    private String status ="ORDER PLACED";

    //Synchronized Method
    public synchronized void updateStatus(String newStatus){
        status =newStatus;
        System.out.println("Order Satus : "+status);
    }

    //Preparing food by Producer
    public synchronized void prepareFood(){
        System.out.println("Restaurant : Preparing food...");

        try{
            Thread.sleep(2000);
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
            return;
        }
        foodready=true;
        notifyAll();
    }

    //Delivery person waits for the food
    public synchronized void deliverFood(){
        while (!foodready){
            System.out.println("Delivery Partner : Waiting for the food...");

            try{
                wait();
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println("Delivery Agent : Food picked up!");
        updateStatus("FOOD IS OUT FOR DELIVERY");
    }
}

class FoodInventory{
    private int stock =10;
    public void purchase(){
        synchronized (this){
            if (stock>0){
                stock--;
                System.out.println("Item purchased. Remaining Item left: "+stock);
            }
            else {
                System.out.println("Out of Stock!!!");
            }
        }
    }
}

public class FoodDeliverySystem {
   static AtomicInteger completedOrder =new AtomicInteger(0);

    public static void main(String[] args) throws Exception{

        FoodOrder order =new FoodOrder();

        Thread resturant = new Thread(()->{
            order.prepareFood();
        },"Restaurant : Thread");

        Thread delivery = new Thread(()->{
            order.deliverFood();
        },"Delivery : Thread");

        delivery.start();
        resturant.start();

        resturant.join();
        delivery.join();

        completedOrder.incrementAndGet();
        System.out.println("Completed Order : "+completedOrder.get());

        //Food Inventory

        FoodInventory inventory = new FoodInventory();


        ExecutorService executor = Executors.newFixedThreadPool(2);

        for (int i=1;i<=3;i++){
            executor.execute(inventory::purchase);

        }

        //for bill callable

        Callable<Integer> billPrint =()->{
            System.out.println("Calculating bill on : "+Thread.currentThread().getName());
            Thread.sleep(1000);
            return 250+50;
        };

        Future<Integer> future = executor.submit(billPrint);

        System.out.println("Bill Generated done: "+future.isDone());

        Integer bill = future.get();
        System.out.println("Net Payable : "+bill);
        System.out.println("Bill Generated !!!!"+future.isDone());

        executor.toString();
        System.out.println("Application Completed");


    }
}
