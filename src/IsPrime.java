import java.util.Scanner;

public class IsPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to check the number is prime or not");
//        int num = sc.nextInt();
//        boolean isprime = true;
//
//
//        if (num <= 1) {
//            isprime = false;
//        } else {
//            for (int i = 2; i < num; i++) {
//                if (num % i == 0) {
//                    isprime = false;
//                    break;
//                }
//            }
//        }
//        if(isprime){
//            System.out.println("Prime number");
//
//        }
//        else {
//            System.out.println("Not prime number");
//        }

        for( int num = 2;num<=100;num++){
            boolean isprime = true;
            for(int i = 2;i< num;i++){
                if(num%i==0){
                    isprime=false;
                    break;
                }
            }
            if (isprime){
                System.out.println(num+" ");
            }
        }
    }
}
