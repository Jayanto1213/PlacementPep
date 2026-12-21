import java.util.Optional;

public class OptionalClass {
    public static void main(String[] args) {
        Optional<String>name=Optional.of("jay");
        System.out.println(name.get());

//        without value Optional.ofNullable()

        String names =null;
        Optional<String> result =Optional.ofNullable(names);
        System.out.println(result);
    }
}
