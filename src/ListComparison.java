import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListComparison {
    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkList =new LinkedList<>();

        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);
        arrayList.add(40);
        arrayList.add(50);

        linkList.add(10);
        linkList.add(20);
        linkList.add(30);
        linkList.add(40);
        linkList.add(50);

        arrayList.add(0,5);
        linkList.add(0,5);

        arrayList.remove(2);
        linkList.remove(2);

        System.out.println("ArrayList : "+arrayList);
        System.out.println("Linkedlist : "+linkList);



    }
}
