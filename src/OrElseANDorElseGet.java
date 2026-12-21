import java.util.Optional;

public class OrElseANDorElseGet {
    public static void main(String[] args) {
        Optional<String>name=Optional.of("Tanu");
        String result =name.orElse(getDefaultName());
        System.out.println(result);


        Optional<String> hello = Optional.of("Jay");
        String result1 = hello.orElseGet(() -> getDefaultName());
        System.out.println(result1);

        Optional<String> name2 = Optional.empty();
        String result2 = name2.orElseThrow(() -> new RuntimeException("Name not found"));
        System.out.println(result2);

    }
    static String getDefaultName(){
        System.out.println("Generating default....");
        return "Guest";
    }
}
