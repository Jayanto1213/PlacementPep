
import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorExample {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Aman");
        names.add("Rohit");
        names.add("Jay");
        names.add("Tanu");

        // Creating ListIterator
        ListIterator<String> itr = names.listIterator();

        // Forward traversal
        System.out.println("Forward Direction:");

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // Backward traversal
        System.out.println("Backward Direction:");

        while (itr.hasPrevious()) {
            System.out.println(itr.previous());
        }
    }
}
