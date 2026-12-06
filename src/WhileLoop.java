import java.util.*;
public class WhileLoop {
    public static void main(String[] args)
    {
//        int i =1;
//        while(i<=5)
//        {
//            System.out.println(i);
//            i++;
//        }

        //adding the total diggit
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int sum = 0;

        while(number !=0)
        {
            int digit = number%10;
            sum = sum+digit;
            number = number/10;
        }

        System.out.println("Total digits = " + sum);
    }
}
