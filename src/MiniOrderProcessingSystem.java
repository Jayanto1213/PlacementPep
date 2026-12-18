public class MiniOrderProcessingSystem {
    public static void main(String[] args) {
        try(PaymentResource1 pr=new PaymentResource1();
        InventoryResource1 ir=new InventoryResource1()){
            pr.pay();
            ir.checkInventory();
        }
        catch (OrderProcessingException or){
            System.out.println("Main exception: "+or.getMessage());
            for (Throwable t:or.getSuppressed()){
                System.out.println("Suppressed exception: "+t.getMessage());
            }
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            for (Throwable t : e.getSuppressed()){
                System.out.println("Suppressed exception: "+t.getMessage());
            }
        }
        finally {
            System.out.println("Order processing completed");
        }

    }
}
class OrderProcessingException extends Exception{
    public OrderProcessingException(String message){
        super(message);

    }
}
class PaymentResource1 implements AutoCloseable{
    void pay()throws OrderProcessingException{
        System.out.println("payment started");
        throw new OrderProcessingException("Payment rejected");
    }
    @Override
    public void close(){
        System.out.println("Payment resource closed");
        throw new RuntimeException("Payment cleanup failed");
    }
}
class InventoryResource1 implements AutoCloseable{
    void checkInventory(){
        System.out.println("Checking inventory");
        throw new RuntimeException("Inventory checked failed");
    }

    @Override
    public void close(){
        System.out.println("Inventory resource closed");
        throw new RuntimeException("Inventory cleanup failed" );
    }
}
