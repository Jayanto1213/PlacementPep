import java.util.LinkedHashSet;
import java.util.Scanner;

public class LinkedHashSetPractice {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        LinkedHashSet<String> employee = new LinkedHashSet<>();

        System.out.print("Enter the size of th array : ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i= 0;i<n;i++){
            System.out.print("Enter the names of the employee : ");
            String names=sc.nextLine().toLowerCase();

            employee.add(names);

        }

        System.out.println("Unique Names : "+employee);

        System.out.print("Enter the name you want to search : " );
        String search =sc.nextLine().toLowerCase();

        if(employee.contains(search)){
            System.out.println("Name founded : "+search);
        }
        else {
            System.out.println("Not Present!!");
        }

        System.out.print("Entter the name you want to remove : ");
        String removeName = sc.nextLine().toLowerCase();

        if (employee.contains(removeName)){
            System.out.println("Named removed : "+employee.remove(removeName));
        }
        else{
            System.out.println("Name not Present!!");
        }
        System.out.println("Final Set : "+employee);
        System.out.println("Final size : "+employee.size());

    }
}
