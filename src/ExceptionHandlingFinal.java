class TransactionException extends Exception{
    public TransactionException(String message){
        super(message);
    }

}

class DatabaseResource1 implements AutoCloseable{
    void connect(){
        System.out.println("Database connected");
    }
    @Override
    public void close(){
        System.out.println("Database connection closed");
    }
}
class TransactionResource implements AutoCloseable{
     void beginTransaction(){
         System.out.println("Transaction started");
     }

      void processTransaction() throws TransactionException{
         System.out.println("Processing transaction");
         throw new TransactionException("Insufficient balance");
     }
     @Override

     public void close(){
         System.out.println("Transaction resource closed");
         throw new RuntimeException("transaction cleanup failed");
     }
}

public class ExceptionHandlingFinal {
    public static void main(String[] args) {
        try(DatabaseResource1 db =new DatabaseResource1();
        TransactionResource tr =new TransactionResource()){

            db.connect();
            tr.beginTransaction();
            tr.processTransaction();

        }
        catch (Exception e){
            System.out.println("Main exception: "+e.getMessage());

            for (Throwable t : e.getSuppressed()) {
                System.out.println("Suppressed: " + t.getMessage());
            }
        }

    }
}
