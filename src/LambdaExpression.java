@FunctionalInterface

interface NoParameter{
    void display();
}

@FunctionalInterface
interface OneParameter{
    void greet(String name);
}
@FunctionalInterface
interface MultipleParameter{
    void sum(int a,int b);
}
@FunctionalInterface
interface ReturnValueParameter{
    int multiply(int a,int b);
}


public class LambdaExpression {
    public static void main(String[] args) {

        //noParameter
        NoParameter obj0=()-> {
            System.out.println("Hello Jay");
            System.out.println("Hello Tanu");
        };
        obj0.display();

        //oneParameter
        OneParameter obj1=name ->{
            System.out.println("Hello "+name);
            System.out.println("Always be happy😊");
        };
        obj1.greet("Nitya");

        //multipleParameter
        MultipleParameter obj2 =(a,b)->{
            System.out.print("Sum of two number : "+a+"+"+b+" = ");
            System.out.println(a+b);
        };
        obj2.sum(11,12);

        //returnValueParameter

        ReturnValueParameter obj3 =(a,b)-> a*b;
        int result =obj3.multiply(5,6);
        System.out.println("Multiplication : "+result);

    }
}
