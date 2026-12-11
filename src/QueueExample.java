import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QueueExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Queue<Integer> numbers = new LinkedList<>();

        numbers.offer(10);
        numbers.offer(29);
        numbers.offer(20);
        numbers.offer(30);
        numbers.offer(70);

        System.out.println("Original Queue : "+numbers);

        System.out.println("Returns the 1st Element : "+numbers.peek());

        System.out.println("Removes and return 1st element : "+numbers.poll());

        System.out.println("Final Queue : "+numbers);

        System.out.println("Size of Queue : "+numbers.size());
    }
}
