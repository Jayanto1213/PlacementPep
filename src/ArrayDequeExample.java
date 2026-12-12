import java.util.ArrayDeque;
import java.util.Scanner;

public class ArrayDequeExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayDeque<String> students= new ArrayDeque<>();

        System.out.print("Enter ths size of the arrayDeque : ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i =0;i< n;i++){
            System.out.print("Enter the name : ");
            String name = sc.nextLine();

            students.addLast(name);

        }
        System.out.println("Originial ArrayDeQue : "+students);

        if(!students.isEmpty()){
            System.out.println("Front : "+students.peekFirst());
            System.out.println("Rear : "+students.peekLast());
        }
        System.out.println("1. Add from the front.");
        System.out.println("2. add from the last.");
        System.out.println("Choose one.");
        int adding = sc.nextInt();
        sc.nextLine();

        if (adding>0&&adding<=2) {
            System.out.print("Enter the name you want to add : ");
            String newName = sc.nextLine();
//            return;

            if (adding == 1) {
                students.addFirst(newName);
            }
            else if (adding == 2){
                students.addLast(newName);
            }
        }
        else {
            System.out.println("Please Inter Valid input!");
        }
        System.out.println("Names are : "+students);

        if(!students.isEmpty()){
            System.out.println("remove : "+students.removeFirst());
        }

        System.out.println("Names : "+students);
        System.out.println("Size : "+students.size());

    }
}
