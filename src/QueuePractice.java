import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueuePractice {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        Queue<Integer> numbers =new LinkedList<>();

        System.out.print("Enter the size of the Queue : ");
        int n = sc.nextInt();

        for (int i =0;i<n;i++){
            System.out.print("Enter the numbers : ");
            int num =sc.nextInt();

            numbers.offer(num);
        }
        System.out.println("------------------------------------------------------");
        System.out.println("Original Queue : "+numbers);
        System.out.println("------------------------------------------------------");


        if (!numbers.isEmpty()) {
            System.out.println("Front element: " + numbers.peek());
        }

        System.out.print("Enter how many no: you want to remove : ");
        int remove = sc.nextInt();
        if (remove<0){
            System.out.println("Please enter non-negative number :");
        }
        else {
            System.out.print("Deleted numbers : " );
            for (int i = 0; i < remove && !numbers.isEmpty(); i++) {
                System.out.print(numbers.poll()+", ");

            }
            System.out.println();
        }

        System.out.println("Final Queue : "+numbers);
        System.out.println("Queue Size : "+numbers.size());

    }
}
