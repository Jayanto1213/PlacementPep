public class EcommerceOrderProcessingSystem {
    public static void main(String[] args) {
        try (DatabaseResource2 dr = new DatabaseResource2();
             PaymentResource pr = new PaymentResource();
             InventoryResource ir = new InventoryResource()) {
            dr.connect();
            pr.processPayment();
            ir.checkStock();
        } catch (PaymentException e) {
            System.out.println(e.getMessage());
            for (Throwable t : e.getSuppressed()) {
                System.out.println("Suppressed exception: " + t.getMessage());

            }
        } catch (InventoryException e) {
            System.out.println(e.getMessage());
            for (Throwable t : e.getSuppressed()) {
                System.out.println("Suppressed exception: " + t.getMessage());
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            for (Throwable t : e.getSuppressed()) {
                System.out.println("Suppressed exception: " + t.getMessage());
            }
        }
    }
}
class PaymentException extends Exception{
    public PaymentException(String message){
        super(message);
    }

}
class InventoryException extends Exception{
    public InventoryException(String message){
        super(message);
    }

}
class OrderException extends Exception{
    public OrderException(String message) {
        super(message);
    }

}
class DatabaseResource2 implements AutoCloseable{
    void connect(){
        System.out.println("Database connected");
    }
    @Override
    public void close(){
        System.out.println("Database closed");
    }

}
class PaymentResource implements AutoCloseable{
    void processPayment() throws PaymentException{
        System.out.println("Processing payment");
        throw  new PaymentException("Payment exception: Payment failed");
    }
    @Override
    public void close(){
        System.out.println("Payment resource closed");
        throw new RuntimeException("Payment cleanup failed");

    }

}
class InventoryResource implements AutoCloseable{
    void checkStock()throws InventoryException{
        System.out.println("Checking inventory");
        throw new InventoryException("Product out of stock");
    }
    @Override
    public void close(){
        System.out.println("Inventory resource closed");
        throw  new RuntimeException("Inventory cleanup failed");
    }

}

