import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class secondhighestsalary {
    public static void main(String[] args) {
        List<Integer> arr =
                Arrays.asList(30000, 45000, 60000, 45000, 70000, 55000);

        int salary= arr.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(-1);
        System.out.println(salary);
//

        System.out.println("===================================collectors.groupingBy and mapping=========================");
        List<String> employees = Arrays.asList(
                "Rahul-HR",
                "Amit-HR",
                "Jay-IT",
                "Tanu-IT",
                "Rohit-Finance",
                "Priya-IT"
        );

        Map<String,List<String>> list =employees.stream()
                .collect(Collectors.groupingBy(e->e.split("-")[1],
                        Collectors.mapping(e->e.split("-")[0],
                                Collectors.toList())));

        System.out.println(list);


        System.out.println("================================partitioningBy=====================");

        List<Integer> numbers =
                Arrays.asList(5, 12, 18, 21, 30, 33, 40, 45);

        Map<Boolean,List<Integer>>  output =numbers.stream()
                .collect(Collectors.partitioningBy(e->e%3==0));

        System.out.println(output);


        System.out.println("=============================Group the numbers [10, 15, 20, 25, 30, 35, 40] " +
                "into even and odd, then count how many numbers are in each group using partitioningBy() " +
                "and counting().==================================");

        List<Integer> nums=Arrays.asList(10, 15, 20, 25, 30, 35, 40);

        Map<Boolean,Long> resultNo=nums.stream()
                .collect(Collectors.partitioningBy(n->n%2==0,Collectors.counting()));


        System.out.println(resultNo);
    }

}
