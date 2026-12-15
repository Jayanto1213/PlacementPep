import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class LinkedHashMapsPractical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Map<Integer,String> employees= new LinkedHashMap<>();

        System.out.print("Enter the number of Employees : ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i=0;i<n;i++){
            System.out.print("Enter the ID : ");
            int id=sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the Name : ");
            String name=sc.nextLine();

            employees.put(id,name);
        }

        System.out.println("Details of employee : "+employees);

        System.out.print("Enter the Id to search the employee details : ");
        int search =sc.nextInt();

        if (employees.containsKey(search)) {
            System.out.println("Student Found: " + employees.get(search));
        } else {
            System.out.println("Student Not Found!");
        }

        System.out.print("Enter Id to delete Employee Details : ");
        int removeId = sc.nextInt();

        String remove = employees.remove(removeId);

        if (remove!=null){
            System.out.println("Deleted Sucessfully : "+employees.remove(removeId));
        }
        else {
            System.out.println("Not found : " );
        }

        System.out.println("Total Employees : "+employees);
        System.out.println("Size : "+employees.size());


    }
}
