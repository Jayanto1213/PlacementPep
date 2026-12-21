import java.util.Arrays;
import java.util.List;

public class StreamAPIadvancedoperations {
    public static void main(String[] args) {
        List<Integer>arr = Arrays.asList(5, 12, 18, 7, 25, 30, 40);
        int result=arr.stream()
                .filter(n->n>15)
                .findFirst()
                .orElse(-1);
        System.out.println("First number greater than 15 : "+result);

        int result1 =arr.stream()
                .filter(n->n%5==0)
                .findAny()
                .orElse(-1);
        System.out.println("Any number divisible by 5 : "+result1);

        int firstEven=arr.stream()
                .filter(n->n%2==0)
                .findFirst()
                .get();
        System.out.println("First even number  : "+firstEven);

        int isGreater=arr.stream()
                .filter(n->n>100)
                .findAny()
                .orElse(-1);

        System.out.println("Number greater than 100 : "+isGreater);


        System.out.println("==============================-------Example--------=============================");

        boolean match = arr.stream()
                .anyMatch(n -> n > 25);

        System.out.println(match);


        boolean allmatch = arr.stream()
                .allMatch(n -> n > 25);

        System.out.println(allmatch);

        boolean noMatch = arr.stream()
                .anyMatch(n -> n < 0);

        System.out.println(noMatch);

        System.out.println("==============================--------Practice-----------=============================");

        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        boolean anyMatch=numbers.stream()
                .anyMatch(n->n>45);
        System.out.println(anyMatch);

        boolean allMatch = numbers.stream()
                .allMatch(n->n>5);
        System.out.println(allMatch);

        boolean nonMatch = numbers.stream()
                .noneMatch(n->n<0);
        System.out.println(nonMatch);

        boolean evenMatch = numbers.stream()
                .allMatch(n->n%2==0);
        System.out.println(evenMatch);

    }
}
