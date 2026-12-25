import java.io.FileInputStream;
import java.io.IOException;

public class FileInputStreamDemo {
    public static void main(String[] args) {
        try(FileInputStream input = new FileInputStream("demo.txt"))
        {
            int data;
            while((data=input.read())!=-1){
                System.out.print((char) data);
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
