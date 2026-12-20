import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.function.Function;



public class PredicateFunctionInterface {
    public static void main(String[] args) {

        //predicate --------test()
        Predicate<Integer> isEligible = age -> age >= 18;

        System.out.println(isEligible.test(25));
        System.out.println(isEligible.test(15));


        //consumer-----accept()
        Consumer<String> printName = name ->
                System.out.println("Hello " + name);

        printName.accept("Jay");


        //supplier --------get()

        Supplier<Integer> randomNo =()->
            (int)(Math.random()*100);
            System.out.println(randomNo.get());


            //function ---------apply()

        Function<String,Integer> findlength=name -> name.length();

        int result =findlength.apply("Jay");

        System.out.println(result);
    }
}

