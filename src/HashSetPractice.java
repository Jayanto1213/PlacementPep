import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class HashSetPractice {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        Set<String> employee =new HashSet<>();

        System.out.print("Enter the Size of the HashSet : ");
        int n= sc.nextInt();
        sc.nextLine();

        for (int i=0;i<n;i++){
            System.out.print("Enter the name: ");
            String names= sc.nextLine();

            if (employee.add(names)) {
                System.out.println("Name added successfully!");
            } else {
                System.out.println("Duplicate name! Already exists.");
            }
        }

        System.out.println("The Unique names : "+employee);
        System.out.print("Enter the namee to search : ");
        String search = sc.nextLine();
        if (employee.contains(search)){
            System.out.println("Name founded : "+search);
        }
        else {
            System.out.println("Name not founded!!");
        }
        System.out.println("Number of unique names : "+employee.size() );
        sc.close();

    }
}
