import java.util.List;
import java.util.Arrays;

public class InstanceMethodArbiaryObject {
    public static void main(String[] args) {

        List<String> names=Arrays.asList("Tanu","Jay","Patel","Runjhun");

        names.forEach(System.out::println);
        System.out.println("\nTo upperCase\n");
        names.stream().map(String::toUpperCase).forEach(System.out::println);

    }
}
