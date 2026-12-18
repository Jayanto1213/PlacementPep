class MyResource2 implements AutoCloseable{
    void useResource(){
        System.out.println("Resource is being used");
    }

    @Override
    public void close(){
        System.out.println("resorce is closed Automatically");

    }
}

public class TryWithResourcePRactice {
    public static void main(String[] args) {
        try(MyResource2 resource = new MyResource2()){
            resource.useResource();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
