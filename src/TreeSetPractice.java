import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetPractice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Set<String> empID =new TreeSet<>();

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Employee ID : ");
            String id = sc.nextLine().toLowerCase();

            empID.add(id);
        }
        System.out.println("Unique ID's : "+empID);

        System.out.println("Smallest ID : "+
                (empID.isEmpty()?"not found!": ((TreeSet<String>)empID).first()));

        System.out.println("Largest ID : "+
                (empID.isEmpty()?"not found":((TreeSet<String>)empID).last()));

        System.out.print("Enter the Id to search");
        String search =sc.nextLine().toLowerCase();
        if (empID.contains(search)){
            System.out.println("ID Founded : "+search);
        }
        else {
            System.out.println("Not Present!");
        }


        System.out.print("Enter the Id to search : ");
        String delete =sc.nextLine().toLowerCase();
        if (empID.remove(delete)){
            System.out.println("ID Deleted : "+empID.remove(delete));
        }
        else {
            System.out.println("Not Present!");
        }

        System.out.println("Final TreeSet<> : "+empID);
        System.out.println("Final TreeSet<> Size : "+empID.size());

    }

}
