import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterMapSortAndCollect {
    public static void main(String[] args) {
        List<Integer> arr= Arrays.asList(20000, 35000, 45000, 25000, 60000, 30000);

      List<Integer>result =arr.stream()
                .filter(t->t>30000)
                .map(t->t+(t*10/100))
                .sorted()
                .collect(Collectors.toList());

        System.out.println((result));

    }
}
