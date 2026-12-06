import java.util.Scanner;

public class Amstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number to check the number amstrong or not");
        int num = sc.nextInt();

        int original= num;
        int temp = num;
        int sum =0;
        int count =0;

        // if anyhow enters 0 then
        if (temp==0){
            count=1;
        }

        // else the total how many digits are there
        else {
            while (temp!=0){
                temp = temp/10;
                count++;
            }
        }
        temp = num;
        while(temp!=0){
            int digit = temp%10;

            // to take out the power of the every indivisual digit
             int power =1;
             for(int i =1; i<=count; i++){
                 power =power*digit;
             }
             // Add the powers to the sum
             sum = sum+power;
             // remove the last digits
             temp = temp/10;
        }
        if (sum==original){
            System.out.println("Amstrong");
        }
        else{
            System.out.println("not Amstrong");
        }
    }
}
