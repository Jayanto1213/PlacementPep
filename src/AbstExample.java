public class AbstExample {
    public static void main(String[] args) {
        Vehicle2 vh=new Bike1();
        vh.start();
        vh.stop();

    }
}
abstract class Vehicle2{
    abstract  void start();
    void  stop(){
        System.out.println("Vechicle Stopped");
    }
}
class Bike1 extends Vehicle2{
    @Override
    void start() {
        System.out.println("Bike Started");
    }
}
