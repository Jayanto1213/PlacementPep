import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamDemo {

    public static void main(String[] args) {

        String text = "Hello Java File Handling";

        try (FileOutputStream output =
                     new FileOutputStream("output.txt")) {

            byte[] data = text.getBytes();

            output.write(data);

            System.out.println("Data written successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}