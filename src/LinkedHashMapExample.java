import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class LinkedHashMapExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<Integer,String> students = new LinkedHashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            students.put(id, name);
        }
        System.out.println("\nStudent Records: " + students);

        System.out.println("Students ID : "+students.keySet());

        System.out.println("Student Name : "+students.values());

        System.out.print("\nEnter ID to search: ");
        int searchId = sc.nextInt();

        if (students.containsKey(searchId)) {
            System.out.println("Student Found: " + students.get(searchId));
        } else {
            System.out.println("Student Not Found!");
        }

        System.out.println("\nAll Student Records:");

        for (Map.Entry<Integer,String>entry:students.entrySet()){
            System.out.println("ID : "+entry.getKey()+", "+entry.getValue());

        }
        System.out.println("Total Students: " + students.size());

    }
}
