import java.util.function.Consumer;

public class InstanceMethodReference {
    void display(String name){
        System.out.println("Welcome "+name);
    }
    public static void main(String[] args) {

        InstanceMethodReference obj = new InstanceMethodReference();

        Consumer<String> ref = obj::display;

        ref.accept("JAY");
        //Reference to an Instance Method of a Particular Object

    }
}
