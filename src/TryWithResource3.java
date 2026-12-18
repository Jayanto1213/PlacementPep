class DatabaseResource implements AutoCloseable{
    void connect(){
        System.out.println("Database Connected");
    }
    void processData(){
        System.out.println("Processing Data");
        throw new ArithmeticException("Exception handled: / by zero");
    }
    @Override
    public void close(){
        System.out.println("Database Connection closed");

    }
}
public class TryWithResource3 {
    public static void main(String[] args) {

        try(DatabaseResource db =new DatabaseResource()){
            db.connect();
            db.processData();


        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
