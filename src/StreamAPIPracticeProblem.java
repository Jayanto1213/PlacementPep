import java.util.Arrays;
import java.util.List;

public class StreamAPIPracticeProblem {
    public static void main(String[] args) {
        List<Integer> arr= Arrays.asList(12, 7, 20, 15, 30, 8, 20);

        arr.stream()
                .filter(n->n>10)
                .map(n->n*2)
                .distinct()
                .sorted()
                .forEach(System.out::println);
    }
}
