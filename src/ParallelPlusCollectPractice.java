import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ParallelPlusCollectPractice {
    public static void main(String[] args) {
        List<Integer> arr =
                Arrays.asList(2, 5, 8, 10, 12, 15, 20, 25, 30);

        List<Integer>result =arr.parallelStream()
                .filter(e->e>10)
                .map(e->e*e)
                .collect(Collectors.toList());
        System.out.println(result);

    }
}
