import java.util.Scanner;
import java.util.Vector;

public class VectorUserInputPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Vector<Integer> numbers= new Vector<>();

        System.out.println("Enter the size of numbers : ");
        int n=sc.nextInt();

        System.out.println("Enter the numbers : ");
        for (int i = 0;i<n;i++) {
            int num = sc.nextInt();

            numbers.add(num);
        }
        System.out.println("Original numbers : "+numbers);

        System.out.println("Add number at the end : ");
        int newnum= sc.nextInt();

        numbers.add(newnum);
        System.out.println("New Added number : "+newnum );

        System.out.println("Enter the Index to Update element : ");
        int index = sc.nextInt();
        if (index>=0&& index < numbers.size()) {

            System.out.println("Element at index "+index+" is "+numbers.get(index));

            System.out.println("New element to update :");
            int newValue= sc.nextInt();
            numbers.set(index,newValue);

        }
        else {
            System.out.println("Invalid index input!");
        }

        System.out.println("Final Vector : "+numbers);


    }
}
