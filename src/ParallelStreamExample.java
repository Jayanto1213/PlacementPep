import java.util.Arrays;
import java.util.List;

public class ParallelStreamExample {
    public static void main(String[] args) {
        List<Integer> arr=Arrays.asList(10,20,30,40,50);
        System.out.println("Sequential stream");

        arr.stream()
                .forEachOrdered(n-> System.out.println(n+"-"+Thread.currentThread().getName()));

        System.out.println("\nParallel stream");

        arr.parallelStream()
                .forEachOrdered(n-> System.out.println(n+" - "+Thread.currentThread().getName()));
    }
}
