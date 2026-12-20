@FunctionalInterface
interface LargestNumber{
    int value(int a,int b);
}

public class LargestNumberUsingLambda {
    public static void main(String[] args) {

        LargestNumber obj=(a,b)-> a>b?a:b;
        int result = obj.value(45,78);
        System.out.println("Largest number : "+result);

    }
}
