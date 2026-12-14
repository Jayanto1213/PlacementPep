import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//        1. Create a HashMap to store student ID and name.
//        2. Add five student records.
//        3. Display all student IDs using keySet().
//        4. Display all student names using values().
//        5. Display every student ID and name using entrySet() and a for-each loop.

public class MapIterationPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        Map<Integer,String> student= new HashMap<>();
        int n = sc.nextInt();
        sc.nextLine();

        for (int i=0;i<n;i++){
            int id=sc.nextInt();
            sc.nextLine();

            String name = sc.nextLine();

            student.put(id,name);
        }

        System.out.println("Student IDs: "+student.keySet());
        System.out.println("Student Names: "+student.values());

        System.out.println("Student Names: ");

        for(Map.Entry<Integer,String> entry : student.entrySet()){
            System.out.println("ID: "+entry.getKey()+", "+"Names: "+entry.getValue());
        }
    }
}
