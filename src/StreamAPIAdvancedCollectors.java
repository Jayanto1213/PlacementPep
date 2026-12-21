import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamAPIAdvancedCollectors {
    public static void main(String[] args) {
        List<Integer> arr = Arrays.asList(5, 10, 5, 20, 10, 30, 20);

        Set<Integer> result = arr.stream()
                .collect(Collectors.toSet());
        System.out.println(result);

        List<String> names=Arrays.asList("Tanu", "jay", "Mahato");

        System.out.println("========================================================");
        String r1=names.stream()
                .collect(Collectors.joining());
        System.out.println(r1);

        String r2=names.stream()
                        .collect(Collectors.joining(","));
        System.out.println(r2);

        String r3 = names.stream()
                        .collect(Collectors.joining("|","[","]"));
        System.out.println(r3);

        System.out.println("==========================groupingBy==============================");

        List<String> name = Arrays.asList("Jay", "Ram", "Tanu", "Isha", "patel");

        Map<Integer,List<String>>re=name.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(re);


        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Map<Boolean, List<Integer>> res = numbers.stream()
                .collect(Collectors.groupingBy(n -> n % 2 == 0));

        System.out.println(res);

        System.out.println("============================");
        List<String> emp = Arrays.asList("Jay", "Rahul", "Ram", "Tanu", "Amit", "Isha", "Rohit");

        Map<Character,List<String>> isResult=emp.stream()
                .collect(Collectors.groupingBy(e->e.charAt(0)));
        System.out.println(isResult);


        System.out.println("===============partitioningBy()=============");
        List<Integer> numberss = Arrays.asList(1, 2, 3, 4, 5, 6);

        Map<Boolean, List<Integer>> resul = numberss.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println(resul);

        System.out.println("++++++++++++Practice+++++++++++++++=");
        List<String> employee = Arrays.asList("Jay", "Ram", "Tanu", "Isha", "patel");

        Map<Boolean, List<String>> namess = employee.stream()
                .collect(Collectors.partitioningBy(n -> n.length()>4));

        System.out.println(namess);

        System.out.println("=====================Collectors.counting()======================");

        List<String> buddy = Arrays.asList("Jay", "patel", "Tanu", "isha");

        Long count = buddy.stream()
                .collect(Collectors.counting());

        System.out.println(count);


        System.out.println("==================practical=====================");
        List<Integer> Num = Arrays.asList(10, 15, 20, 25, 30, 35);

        Long evenCount = Num.stream()
                        .filter(e->e%2==0)
                                .collect(Collectors.counting());

        System.out.println("Even numbers: " + evenCount);

        System.out.println("=================real world problem======================");
        List<String> departments = Arrays.asList("IT", "HR", "IT", "Finance", "HR", "IT");

        Map<String,Long> output=departments.stream()
                .collect(Collectors.groupingBy(dept->dept,Collectors.counting()));
        System.out.println(output);



    }
}
