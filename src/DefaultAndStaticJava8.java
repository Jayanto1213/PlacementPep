
interface Vehicle1{
    void start();

    default void stop(){
        System.out.println("Car Stopped");
    }

    static void info(){
        System.out.println("Cars are generally used for transportation");
    }
}

class Car3 implements Vehicle1{
    @Override
    public void start(){
        System.out.println("car started");
    }
}

public class DefaultAndStaticJava8 {
    public static void main(String[] args) {

        Car3 cc=new Car3();
        cc.start();
        cc.stop();

        Vehicle1.info();

    }
}
