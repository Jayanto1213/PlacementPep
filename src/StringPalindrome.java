import java.util.Scanner;

public class StringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String to check its Palindrome or not??");
        String s=sc.nextLine();
        String reverse = "";

        if(!s.isEmpty()){
            for (int i= s.length()-1;i>=0;i--){
                reverse +=s.charAt(i);
            }
            if (s.equals(reverse)){
                System.out.println("palindrome : "+reverse);
            }
            else {
                System.out.println("Not palindrome : "+reverse);
            }
        }
        else {
            System.out.println("Not entered any String Input!!!!");
        }
    }
}
