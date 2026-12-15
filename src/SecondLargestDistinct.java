import java.util.Scanner;

public class SecondLargestDistinct {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int l=Integer.MIN_VALUE;
        int sL=Integer.MIN_VALUE;
        boolean found=false;

        int n=sc.nextInt();

        for (int i=0;i<n;i++){
            int num =sc.nextInt();

            if(num>l){
                sL=l;
                l=num;

                if (sL!=Integer.MIN_VALUE){
                    found=true;
                }

            }
            else if (num>sL && num<l){
                sL=num;
                found=true;
            }
        }
        if(found){
            System.out.println(sL);
        }
        else {
            System.out.println("invalid");
        }
    }
}
