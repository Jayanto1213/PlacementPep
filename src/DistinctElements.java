import java.util.HashSet;
import java.util.Scanner;

public class DistinctElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashSet<Integer> distinct = new HashSet<>();

        int n= sc.nextInt();
        for (int i=0;i<n;i++){
            int nums =sc.nextInt();

            distinct.add(nums);
        }
        System.out.println(distinct.size());
        sc.close();
    }
}
