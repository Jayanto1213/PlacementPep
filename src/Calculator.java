import java.util.function.Function;

public class Calculator {

    static int square(int num){
        return num*num;
    }
    public static void main(String[] args) {

        Function<Integer,Integer> obj=
                Calculator::square;
        int result =obj.apply(5);
        System.out.println(result);


    }
}
