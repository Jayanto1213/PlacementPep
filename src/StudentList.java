import java.util.ArrayList;
import java.util.List;

public class StudentList {
    public static void main(String[] args) {
        List<String> name= new ArrayList<>();
        name.add("Tanu");
        name.add("Jayanto");
        name.add("Patel");
        name.add("Runjhun");
        name.add("isha");

        System.out.println("Original List : "+name);
        System.out.println("-------------------------------------------------------");
        System.out.println("Index 2 : "+name.get(2));
        System.out.println("Changes to : "+name.set(4,"Anonymous"));
        System.out.println("Removes : "+name.remove(3));
        System.out.println();
        System.out.println("Final List : "+name);
        System.out.println("size : "+name.size());

    }
}
