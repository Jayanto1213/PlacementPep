import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        Set<Integer> numbers = new HashSet<>();

        System.out.print("Enter the size of the Set : " );
        int n = sc.nextInt();

        for (int i=0;i<n;i++){
            System.out.print("Enter the number : " );
            int num = sc.nextInt();

            numbers.add(num);
        }
        System.out.println("HashSet : "+numbers);

        System.out.print("Enter the number to search : ");
        int search =sc.nextInt();

        if (numbers.contains(search)){
            System.out.println("Number founded!");
        }
        else {
            System.out.println("Number not found!");
        }

        System.out.println("total unique numbers : "+numbers.size());

        System.out.print("enter the number to remove from Set : " );
        int remove = sc.nextInt();

        if (numbers.remove(remove)){
            System.out.println("removed number : "+remove);

        }
        else {
            System.out.println("Number does not exist!");
        }

        System.out.println("Updated Hashset : "+numbers);

        sc.close();


    }
}
