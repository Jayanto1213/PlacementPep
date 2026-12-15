import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class TreeMapPractical {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        Map<Integer,String> employees = new TreeMap<>();

        /*to avoid the to much type casting
        * TreeMap<Integer,String> employees = new TreeMap<>();
        * */


        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter employee name: ");
            String name = sc.nextLine().toLowerCase();

            employees.put(id, name);
        }

        System.out.println("Employ Detsils : "+employees );

        System.out.print("\nEnter ID to search: ");
        int searchId = sc.nextInt();

        if (employees.containsKey(searchId)) {
            System.out.println("Employee Found: " + employees.get(searchId));
        } else {
            System.out.println("Employee Not Found!");
        }

        System.out.println("Samllest ID : "+((TreeMap<Integer,String>) employees).firstEntry());

        System.out.println("Largest ID : "+((TreeMap<Integer,String>) employees) .lastEntry());
        /*to avoid the to much type casting
        * System.out.println("Largest ID : "+employees.lastEntry());
        * */

        sc.close();
    }
}
