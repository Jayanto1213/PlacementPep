import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyImageDemo {
    public static void main(String[] args) {
        try{
            FileInputStream input =new FileInputStream("photo.jpg");

            FileOutputStream output =new FileOutputStream("photo_copy.jpg");

            int data;
            while ((data=input.read())!=-1){
                output.write(data);
            }
            input.close();
            output.close();

            System.out.println("Imaged copied successfully");
        }
        catch(IOException e)
        {
            System.out.println("Error: "+e.getMessage());
        }
    }
}
