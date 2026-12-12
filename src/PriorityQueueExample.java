import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer> numbers = new PriorityQueue<>();

        numbers.offer(20);
        numbers.offer(30);
        numbers.offer(10);
        numbers.offer(40);
        numbers.offer(50);

        System.out.println("original PriorityQueue : "+numbers);

        System.out.println("highest Priority : "+numbers.peek());

        System.out.println("Revoved : "+numbers.poll());
        System.out.println("Revoved : "+numbers.poll());

        System.out.println("Remaining queue : "+numbers);

    }
}
