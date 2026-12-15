import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {

        Map<Integer,String> students = new TreeMap<>();

        students.put(103, "Abhi");
        students.put(101, "Jay");
        students.put(104, "Rahul");
        students.put(102, "Tanu");

        System.out.println(students);
    }
}
