@FunctionalInterface
interface Message{
    void show();
}
@FunctionalInterface
interface Greeting{
    void greet(String name);
}
@FunctionalInterface
interface Subtrscting{
    void minus(int a,int b );
}
@FunctionalInterface
interface ReturnValue{
    int value(int a,int b);
}

public class LambdaExpressionPractice {
    public static void main(String[] args) {
        Message obj =()->
            System.out.println("Welcome to Java 8!");
        obj.show();

        //one paramereter
        Greeting gt =name -> {
            System.out.println("Hello "+name);
        };
        gt.greet("Nitya");


        //multiple parameter
        Subtrscting sb =(a,b)->
                System.out.println("Answer "+(a-b));

        sb.minus(12,11);

        //return value
        ReturnValue rv=(a,b)->a/b;

        int result =rv.value(12,11);
        System.out.println("result : "+result);

    }
}
