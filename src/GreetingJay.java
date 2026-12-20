import java.util.function.Consumer;

public class GreetingJay {
    void greet(String name){
        System.out.println("Hello my love : "+name);
    }
    public static void main(String[] args) {

        GreetingJay obj=new GreetingJay();
        Consumer<String>ref = obj::greet;
        ref.accept("Tanu");

    }
}
