@FunctionalInterface
interface LargestNumber {
    int value(int[] arr);
}

public class LargestNumberUsingLambda {
    public static void main(String[] args) {

        LargestNumber obj = (arr) -> {
            int max = arr[0];

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                }
            }

            return max;
        };

        int result = obj.value(new int[]{23, 34, 24, 35, 56, 78});
        System.out.println("Largest number in array: " + result);

        int a = 45, b = 78, c = 243;
        int largest = Math.max(Math.max(a, b), c);

        System.out.println("Largest among three numbers: " + largest);
    }
}