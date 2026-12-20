import java.util.function.Predicate;

public class PredicateFunctionInterface {
    public static void main(String[] args) {
        Predicate<Integer> isEligible = age -> age >= 18;

        System.out.println(isEligible.test(25));
        System.out.println(isEligible.test(15));
    }
}

