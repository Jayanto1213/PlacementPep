import java.util.Arrays;
import java.util.List;

public class ParallelStreamPractice {
    public static void main(String[] args) {
        List<Integer> arr= Arrays.asList(5, 10, 15, 20, 25, 30, 35, 40);

        arr.parallelStream()
                .filter(n->n%10==0)
                .map(n->n*n)
                .forEachOrdered(n-> System.out.println(n+" - "+Thread.currentThread().getName()));
    }
}
