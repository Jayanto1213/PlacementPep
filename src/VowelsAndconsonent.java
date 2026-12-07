import java.util.Scanner;

public class VowelsAndconsonent {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter the String !");
        String s=sc.nextLine();

        int vowels=0;
        int consonent=0;

        for (int i=0;i<s.length();i++){
            char ch =Character.toLowerCase( s.charAt(i));
                if (ch >= 'a' && ch <= 'z') {
                    if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                        vowels++;
                    }
                    else {
                        consonent++;
                    }

                }
      }
        System.out.println(vowels+" Vowels");
        System.out.println(consonent+" Consonent");
    }
}
