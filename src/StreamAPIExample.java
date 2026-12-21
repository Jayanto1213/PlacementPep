import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPIExample {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(10,15,10,20,35,25,30);
        arr.stream()
                .filter(num->num>20)
                .forEach(System.out::println);

        System.out.println(".filter()");
        arr.stream()
                .filter(n->n %2 == 0)
                .forEach(System.out::println);

        System.out.println(".map()");
        arr.stream()
                .map(n->n*n)
                .forEach(System.out::println);

        System.out.println("sorted()");
        arr.stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println("distinct()");
        arr.stream()
                .distinct()
                .forEach(System.out::println);

        System.out.println("Combine operations:");

        arr.stream()
                .filter(n->n>0)
                .map(n->n*n)
                .sorted()
                .distinct()
                .forEach(System.out::println);

        System.out.println("collect()");

        List<Integer> result =arr.stream()
                .filter(n->n>20)
                .collect(Collectors.toList());

    }
}
