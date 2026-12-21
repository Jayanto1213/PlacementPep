import java.util.function.Supplier;

public class ConstructorRefeerencePractical {
    ConstructorRefeerencePractical(){
        System.out.println("ConstructorReferencePractical object created");
    }

    public static void main(String[] args) {
        Supplier<ConstructorRefeerencePractical> obj =ConstructorRefeerencePractical::new;
        ConstructorRefeerencePractical r1 =obj.get();
    }
}
