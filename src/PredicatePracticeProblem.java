import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredicatePracticeProblem {
    public static void main(String[] args) {
        Predicate<Integer> isPositive=num->num>0;
        System.out.println("10 is positive: "+isPositive.test(10));
        System.out.println("-5 is positive: "+isPositive.test(-5));

        Consumer<String> person=name->
                System.out.println("Name: "+name.toUpperCase());
        person.accept("jay");


        Supplier<Integer> numb=()->
                (int)(Math.random()*100);
        System.out.println(numb.get());


        Function<Double, Double> discount =
                price -> price - (price * 0.10);
        double finalPrice = discount.apply(1000.0);

        System.out.println("Final price: " + finalPrice);



        List<String> names = Arrays.asList("jay", "rahul", "amit");

        Function<String, String> convert = name -> name.toUpperCase();

        names.stream()
                .map(convert)
                .forEach(System.out::println);

    }
}
