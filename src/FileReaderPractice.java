import java.io.FileReader;
import java.io.IOException;

public class FileReaderPractice {
    public static void main(String[] args) {
        int count=0;
        int vowels=0;
        int consonent =0;
        int spaces=0;
        int digits=0;
        try(FileReader reader = new FileReader("employee.txt")){

            int data;

            while((data=reader.read())!=-1) {
                char chr = (char) data;

                System.out.print(chr);
                count++;

                if (Character.isLetter(chr)) {
                    char ch = Character.toLowerCase(chr);

                    if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                        vowels++;
                    } else {
                        consonent++;
                    }


                } else if (Character.isDigit(chr)) {
                    digits++;
                }
                else if (chr==' '){
                    spaces++;
                }
            }

            System.out.println("\nTotal character : "+count);
            System.out.println("\nTotal vowels : "+vowels);
            System.out.println("Total consonants: " + consonent);
            System.out.println("Total digits: " + digits);
            System.out.println("Total spaces: " + spaces);

        }
        catch (IOException e)
        {
            System.out.println("error reading file");
            e.printStackTrace();
        }
    }
}
