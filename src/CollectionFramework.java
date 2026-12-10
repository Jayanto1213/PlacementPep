import java.util.ArrayList;
import java.util.List;

public class CollectionFramework {
    public static void main(String[] args) {
        List<Integer> num = new ArrayList<>();
        num.add(10);
        num.add(20);
        num.add(10);
        num.add(30);

        List<String> name = new ArrayList<>();

        name.add("Tanu");
        name.add("Jayanto");
        name.add("Patel");
        name.add("Runjhun");
        name.add("isha");

        System.out.println(num);
        System.out.println("Prints value of 2nd Index "+num.get(2));
        System.out.println("Changing the element in index 3 "+num.set(3,40));
        System.out.println("Removing the element from index 2 "+num.remove(2));
        System.out.println("Length of the ArrayList "+num.size());
        System.out.println(num);
        System.out.println("---------------------------------------------------------------");
        System.out.println(name);
        System.out.println("Name : "+name.get(1));
        name.set(4,"anonymous");
        System.out.println("size : "+ name.size());
        name.remove(3);
        System.out.println(name.set(3,"Gandu Patel"));
        System.out.println(name.add("Anonymous"));
        System.out.println("Final List : "+name);
    }
}
