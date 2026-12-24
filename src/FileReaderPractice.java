import java.io.FileReader;
import java.io.IOException;

public class FileReaderPractice {
    public static void main(String[] args) {
        int count=0;
        int vowels=0;
        try(FileReader reader = new FileReader("employee.txt")){

            int data;

            while((data=reader.read())!=-1) {
                char ch = (char) data;
                System.out.print(ch);
                count++;

                ch =Character.toLowerCase(ch);

                if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                    vowels++;
                }


            }

            System.out.println("\nTotal character : "+count);
            System.out.println("\nTotal vowels : "+vowels);

        }
        catch (IOException e)
        {
            System.out.println("error reading file");
            e.printStackTrace();
        }
    }
}
