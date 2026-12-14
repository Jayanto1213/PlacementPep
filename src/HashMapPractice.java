import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HashMapPractice {


// 1. Accepts the number of students.
// 2. Accepts each student's roll number and name.
// 3. Stores them in HashMap<Integer, String>.
// 4. Displays all student records.
// 5. Searches for a student using roll number.
// 6. Removes a student using roll number.
// 7. Displays the final records and size.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<Integer, String> studentDetails = new HashMap<>();

        System.out.print("Enter number of Students : ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.print("Enter the Student rollNo : ");
            int rollNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the Student name : ");
            String name = sc.nextLine().toLowerCase();

            studentDetails.put(rollNo, name);
        }
        System.out.println("Displaying  all student records : "+studentDetails);

        System.out.print("Enter RollNo to search Student Details : ");
        int searchId = sc.nextInt();

        if(studentDetails.containsKey(searchId)){
            System.out.println("Student Details : "+studentDetails.get(searchId));
        }
        else {
            System.out.println("Not Found!!");
        }

        System.out.print("Enter RollNo to delete Student Details : ");
        int removeId = sc.nextInt();

        String removeStudent = studentDetails.remove(removeId);

        if(removeStudent!=null){
            System.out.println("Deleted Successfully : "+studentDetails.remove(removeId));
        }
        else{
            System.out.println("Alleady Not Present !");
        }

        System.out.println("Updated Student Details : "+studentDetails);
        System.out.println("Total Students : "+studentDetails.size());

        sc.close();


    }
}
