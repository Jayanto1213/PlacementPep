public class Abstraction {
    public static void main(String[] args) {
//        Doggie dog=new Doggie();
        Animal4 dog =new Doggie();// upcasting
        dog.sound();
        dog.sleep();
    }
}
abstract class Animal4{
    abstract void sound();
    void sleep(){
        System.out.println("Sleeping");
    }

}
class Doggie extends Animal4{
    @Override
    void sound(){
        System.out.println("bhaooo bhaoooo");
    }
}
