import java.util.Scanner;

public class TraverseTheArray {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the size of the array : ");
        int n = sc.nextInt();

        int arr[]=new int[n];
        System.out.println("enter the elements");
        for (int i=0;i<arr.length;i++)
        {
            arr[i]= sc.nextInt();

        }
        System.out.println("Array elements : ");
        for (int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
    }
}
