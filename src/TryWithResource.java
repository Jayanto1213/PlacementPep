class MyResource implements AutoCloseable{
    void use(){
        System.out.println("Resource is being used");

    }
    @Override
    public void close(){
        System.out.println("Resource is closed");
    }
}
public class TryWithResource {
    public static void main(String[] args) {
//        MyResource obj = new MyResource();

        try(MyResource obj =new MyResource()){
            obj.use();
        }
    }

}
