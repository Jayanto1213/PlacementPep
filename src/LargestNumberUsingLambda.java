@FunctionalInterface
<<<<<<< HEAD
interface LargestNumber{
=======
interface LargestNumber {
>>>>>>> new-version
    int value(int[] arr);
}

public class LargestNumberUsingLambda {
    public static void main(String[] args) {

<<<<<<< HEAD
        LargestNumber obj=(arr)->{
=======
        LargestNumber obj = (arr) -> {
            int max = arr[0];
>>>>>>> new-version

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                }
            }

            return max;
        };

<<<<<<< HEAD
        int result =obj.value(new int[]{23,34,24,35,56,78});
        System.out.println("largestNumber in an Array : "+result);
=======
        int result = obj.value(new int[]{23, 34, 24, 35, 56, 78});
        System.out.println("Largest number in array: " + result);
>>>>>>> new-version

        int a = 45, b = 78, c = 243;
        int largest = Math.max(Math.max(a, b), c);

        System.out.println("Largest among three numbers: " + largest);
    }
}