import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapExample {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        Map<Integer,String> employee =new HashMap<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i=0;i<n;i++){
            System.out.print("Enter the ID : ");
            int id=sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the name : ");
            String name =sc.nextLine().toLowerCase();

            employee.put(id,name);
        }

        System.out.println("Employee Records: " + employee);

        System.out.print("Enter ID to search: ");
        int searchId = sc.nextInt();

        if(employee.containsKey(searchId)){
            System.out.println("Employee Found : "+employee.get(searchId));
        }
        else{
            System.out.println("employee not Found !!");
        }
        System.out.println("Total Employee : "+employee.size());


    }
}
