
import java.util.*;

public class MapMethodsExample {
    public static void main(String[] args) {

        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Jay");
        students.put(102, "Tanu");
        students.put(103, "Abhi");

        // Display all keys
        System.out.println("Student IDs: " + students.keySet());

        // Display all values
        System.out.println("Student Names: " + students.values());

        // Display all key-value pairs
        System.out.println("Student Records:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("ID: " + entry.getKey() +
                            ", Name: " + entry.getValue()
            );
        }
    }
}
