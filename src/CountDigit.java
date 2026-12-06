import java.util.Scanner;

public class CountDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Entet the number to count the digit : ");
        int num = sc.nextInt();

        int count =0;
//        do {
//            num = num/10;
//            count++;
//        }
//        while(num!=0);
//        System.out.println("total digit : "+count);


        // using while and if else

        if (num==0){
            count=1;
        }
        else {
            while(num!=0)
            {
                num = num/10;
                count++;
            }

        }
        System.out.println("total digit : "+count);
    }
}
