import java.util.Optional;

public class OrElseANDorElseGet {
    public static void main(String[] args) {
        Optional<String>name=Optional.of("Tanu");
        String result =name.orElse(getDefaultName());


    }
    static String getDefaultName(){
        System.out.println("Generating default....");
        return "Guest";
    }
}
