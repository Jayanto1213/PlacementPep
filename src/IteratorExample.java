
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorExample {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Rahul");
        names.add("Aman");
        names.add("Rohit");
        names.add("Jay");
        names.add("Tanu");

        // Creating Iterator
        Iterator<String> itr = names.iterator();

        // Traversing elements
        while (itr.hasNext()) {

            String name = itr.next();

            System.out.println(name);
        }
    }
}
