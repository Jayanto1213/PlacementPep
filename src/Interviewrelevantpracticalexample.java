import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Interviewrelevantpracticalexample {
    public static void main(String[] args) {

        System.out.println("collect() :\n");
        List<String> names= Arrays.asList("Tanu","Jay","Patel","Isha");

        List<String>result=names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(result);

        List<Integer>arr1=Arrays.asList(5, 12, 18, 7, 25, 30, 12);

        List<Integer> result1=arr1.stream()
                .filter(n->n>10)
                .map(n->n*3)
                .distinct()
                .collect(Collectors.toList());
        System.out.println(result1);
        System.out.println("Original List : "+arr1);

        System.out.println("\nReduce()\n");

        List<Integer>num =Arrays.asList(5, 10, 15, 20, 25);

        int sum=num.stream()
                .reduce(0,(a,b)->a+b);
        System.out.println("Sum : "+sum);
        int product =num.stream()
                .reduce(1,(a,b)->a*b);
        System.out.println("Product : "+product);


        System.out.println("\ncount()");
        List<Integer> numbers = Arrays.asList(12, 5, 30, 8, 45, 20, 3);

        long count =numbers.stream()
                .count();
        System.out.println(count);

        System.out.println("\ncount() grater then 10");
        long count1 =numbers.stream()
                .filter(n->n>10)
                .count();
        System.out.println(count1);


        System.out.println("\nmin()");

        int min=numbers.stream()
                .min(Integer::compareTo)
                .get();
        System.out.println(min);

        System.out.println("\nmax()");

        int max=numbers.stream()
                .max(Integer::compareTo)
                .get();
        System.out.println(max);

        System.out.println("==============================================");
        List<Integer> arr = Arrays.asList(10, 25, 30, 15, 40, 5, 20);

        long count2= arr.stream()
                .filter(n->n>15)
                .count();
        System.out.println("Count of elements greater then 15 : "+count2);

        int sum1=arr.stream()
                .filter(n->n%2==0)
                .reduce(0,(a,b)->a+b);
        System.out.println("Sum of even numbers : "+sum1);

        int max1= arr.stream()
                .filter(n->n>10)
                .max(Integer::compareTo)
                .get();
        System.out.println("Maximum number after greater then 10 : "+max1);

        List<Integer> result3 = arr.stream()
                .filter(n->n% 2!=0)
                .collect(Collectors.toList());
        System.out.println("New list colleting odd numbers using collect() : "+result3);
        System.out.println("Original List<> : "+arr);



    }
}
