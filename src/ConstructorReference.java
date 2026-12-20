import java.util.function.Supplier;

public class ConstructorReference {
    ConstructorReference(){
        System.out.println("ConstructorReference object created");
    }
    public static void main(String[] args) {
        Supplier<ConstructorReference> obj= ConstructorReference::new;
        ConstructorReference cr1=obj.get();

    }
}
