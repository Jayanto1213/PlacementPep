import java.io.*;

public class FileHandlingPractice3 {
    public static void main(String[] args) {
        try(BufferedInputStream input =new BufferedInputStream(new FileInputStream("photo.jpg"));

            BufferedOutputStream output =new BufferedOutputStream(new FileOutputStream("backup.jpg"))
        ){
            byte[] buffer =new byte[1024];
            int data;

            while ((data=input.read(buffer))!=-1){
                output.write(buffer,0,data);
            }
            System.out.println("image backup successfully");

        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
