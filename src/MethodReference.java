import java.util.function.Consumer;

public class MethodReference {



    public static void main(String[] args) {
        Consumer<String> obj=
                System.out::println;
        obj.accept("Tanu");
    }
}
