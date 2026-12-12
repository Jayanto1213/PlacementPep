import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class PriorityQueuePractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PriorityQueue<Integer> numbers = new PriorityQueue<>(Collections.reverseOrder());

//        PriorityQueue<Integer> numbers = new PriorityQueue<>();

        System.out.print("Enter the Size of the elements : ");
        int n = sc.nextInt();

        for (int i=0;i<n;i++){
            System.out.print("Entert the numbers : ");
            int num= sc.nextInt();

            numbers.offer(num);
        }
        System.out.println("Original P.Queue : "+numbers);

        if(!numbers.isEmpty()){
            System.out.println("Higest Priority : "+numbers.peek());

        }

        System.out.print("how manu elements you want to remove : ");
        int remove = sc.nextInt();

        if (remove<0){
            System.out.println("enter valid non- negative numbers");
            return;

        }
        else {
            for(int i=0;i<remove && !numbers.isEmpty();i++){
                System.out.println("removed : "+numbers.poll());

            }
        }
        System.out.println("Remaining Queue : "+numbers);
        System.out.println("size : "+numbers.size());

    }
}
