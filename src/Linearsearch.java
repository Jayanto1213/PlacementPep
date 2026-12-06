import java.util.Scanner;

public class Linearsearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[]={30,24,65,44,34,23,67,5};
        boolean found = false;

        System.out.println("Enter the number to find ");
        int target = sc.nextInt();

        for (int i=0;i<arr.length;i++)
        {
            if (arr[i]==target)
            {
                System.out.println("Element found in index : "+i);
                found=true;
                break;
            }
        }
        if (!found)
        {
            System.out.println("element not found");
        }
    }
}
