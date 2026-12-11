import java.util.Scanner;
import java.util.Stack;

public class StackPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> numbers = new Stack<>();

        System.out.print("Enter the Index Size : ");
        int n = sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.print("Enter the Element : ");
            int num =sc.nextInt();

            numbers.push(num);
        }
        System.out.println("--------------------------------------------------------");
        System.out.println("Original Stack : "+numbers);
        System.out.println("--------------------------------------------------------");

        if(!numbers.empty()){
            System.out.println("Dispalying the top element : "+numbers.peek());
        }

//       if(!numbers.empty()){
//           System.out.println("Removing Two element from the stack : "+numbers.pop());
//       }
//        if(!numbers.empty()){
//            System.out.println("Removing Two element from the stack : "+numbers.pop());
//        }
        System.out.print("Enter how many Elements you want to delete : ");
        int d = sc.nextInt();
        for(int i=0;i<d && !numbers.empty();i++){
            System.out.println("Removed element from the stack : "+numbers.pop());
        }

        System.out.println("Final Stack : "+numbers);
        System.out.println("Stack Size : "+numbers.size());
    }
}
