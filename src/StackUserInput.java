import java.util.Scanner;
import java.util.Stack;

public class StackUserInput {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        Stack<Integer> numbers =new Stack<>();

        System.out.println("Enter the size of Index:");
        int n = sc.nextInt();

        System.out.println("Enter the Elements:");
        for(int i=0; i<n;i++){
            int num=sc.nextInt();

            numbers.push(num);

        }
        System.out.println("Original Stack : "+numbers);

        if(!numbers.empty()){
            System.out.println("Top element : "+numbers.peek());
        }
        if (!numbers.empty()){
            System.out.println("removed Element : "+numbers.pop());
        }

        System.out.println("Final Stack : "+numbers);
    }
}
