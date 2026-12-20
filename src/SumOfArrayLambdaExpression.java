@FunctionalInterface
interface ArrayCalculator{
    int arraySum(int[] arr);
}

public class SumOfArrayLambdaExpression {
    public static void main(String[] args) {

        ArrayCalculator obj=(arr)->{

            int sum =0;
            for (int i=0;i<arr.length;i++){
                sum+=arr[i];
            }
            return sum;
        };
        int result =obj.arraySum(new int[]{23,24,43,56,56,22});
        System.out.println("Sum of array : "+result);
    }
}
