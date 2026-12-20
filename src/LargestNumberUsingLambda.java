@FunctionalInterface
interface LargestNumber{
    int value(int a,int b,int c);
}

public class LargestNumberUsingLambda {
    public static void main(String[] args) {

        LargestNumber obj=(a,b,c)->Math.max(Math.max(a,b),Math.max(a,c)) ;
        int result = obj.value(45,78,243);
        System.out.println("Largest number : "+result);

    }
}
