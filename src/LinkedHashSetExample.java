import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class LinkedHashSetExample {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        Set<Integer> numbers = new LinkedHashSet<>();
        System.out.print("enter the size of the set : ");
        int n= sc.nextInt();

        for (int i=0;i<n;i++){
            System.out.print("Enter the number : ");
            int num =sc.nextInt();

            numbers.add(num);
        }
        System.out.println("Unique numbers : "+numbers);
        System.out.println("Total unique numbers : "+numbers.size());

        System.out.print("Enter the number to search : ");
        int search =sc.nextInt();

        if(numbers.contains(search)){
            System.out.println("Number founded : "+search);

        }
        else {
            System.out.println("Number not found !!");
        }

    }
}
