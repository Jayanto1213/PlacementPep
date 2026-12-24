import java.io.FileReader;
import java.io.IOException;

public class FileReaderDemo {
    public static void main(String[] args) {
        int count =0;
        try(FileReader reader =new FileReader("Student.txt"))
        {
            int data;
            while ((data=reader.read())!=-1){
                System.out.println((char) data);
                count++;
            }
            System.out.println("\nTotal character: "+count);
        }
        catch(IOException e)
        {
            System.out.println("error reading data");
            e.printStackTrace();
        }
    }
}
