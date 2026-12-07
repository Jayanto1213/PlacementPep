import java.util.Scanner;

public class StringPractical {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the text to view.");
        String s= sc.nextLine();

        if(!s.isEmpty()){
            System.out.println(s.length());
            System.out.println(s.charAt(0));
            System.out.println(s.toUpperCase());
            System.out.println(s.equals("Java"));
        }
        else {
            System.out.println("the String is empty");
        }

        sc.close();

    }
}
