import java.io.*;

public class BufferedImageCopy {
    public static void main(String[] args) {
        try(
                BufferedInputStream input =new BufferedInputStream(
                        new FileInputStream("photo.jpg"));

                BufferedOutputStream output =new BufferedOutputStream(
                        new FileOutputStream("photo_copy_buggered.jpg"));
                ){
            byte[] buffer =new byte[1024];
            int bytesRead;

            while((bytesRead=input.read(buffer))!=-1){
                output.write(buffer,0,bytesRead);

            }
            System.out.println("image copied successfully");
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
