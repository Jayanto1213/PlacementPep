import java.util.Arrays;
import java.util.List;

public class StreamAPIadditionaloperations {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(10, 20, 30, 40, 50);

        System.out.println("========limit()=========");
        arr.stream()
                .limit(3)
                .forEach(System.out::println);

        System.out.println("===========skip()=========");
        arr.stream()
                .skip(2)
                .forEach(System.out::println);

        System.out.println("========Combining both=============");
        arr.stream()
                .skip(2)
                .limit(3)
                .forEach(System.out::println);

        System.out.println("===============peek()=============");
        arr.stream()
                .filter(n->n>20)
                .peek(n-> System.out.println("after .filter : "+n))
                .map(n->n*n)
                .peek(n-> System.out.println("After .map : "+n))
                .forEach(System.out::println);


        System.out.println("================================Practice Problem==================================");

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 60, 70);

        numbers.stream()
                .limit(3)
                .forEach(System.out::println);

        numbers.stream()
                .skip(3)
                .forEach(System.out::println);

        numbers.stream()
                .skip(2)
                .limit(3)
                .forEach(System.out::println);

        numbers.stream()
                .filter(n->n>0)
                .peek(n-> System.out.println("Processing: "+n))
                .map(n->n*2)
                .forEach(System.out::println);
    }
}
