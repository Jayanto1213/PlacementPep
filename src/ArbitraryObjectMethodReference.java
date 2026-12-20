import java.util.Arrays;
import java.util.List;

public class ArbitraryObjectMethodReference {
    public static void main(String[] args) {
        List<String> name = Arrays.asList("Tanu","Jay");

        name.forEach(System.out::println);
        System.out.println();
        name.stream().map(String::toUpperCase).forEach(System.out::println);
    }
}
