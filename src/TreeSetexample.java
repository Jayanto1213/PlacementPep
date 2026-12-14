import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetexample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Set<Integer> numbers = new TreeSet<>();

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter number: ");
            int num = sc.nextInt();

            numbers.add(num);
        }
        System.out.println("Sorted unique numbers: " + numbers);

        System.out.print("Enter number to search: ");
        int search = sc.nextInt();

        if (numbers.contains(search)) {
            System.out.println("Number found!");
        } else {
            System.out.println("Number not found!");
        }
        System.out.println("Total unique numbers: " + numbers.size());

        System.out.println("Samllest number : "+
                (numbers.isEmpty()?"no elements" :((TreeSet<Integer>)numbers).first()));

        System.out.println("LArgest number : "+
                (numbers.isEmpty()?"No elements":((TreeSet<Integer>)numbers).last()));


    }
}
