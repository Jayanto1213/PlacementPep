import java.io.FileReader;
import java.io.IOException;

public class IOExceptionFileReader {
    public static void main(String[] args) {
        try{
            FileReader reader =new FileReader("student.txt");
            int data;
            while((data = reader.read())!= -1){
                System.out.println((char) data);
            }
            reader.close();
        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
