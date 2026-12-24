import java.io.File;
import java.io.IOException;

public class FileHandlingFileCreation {
    public static void main(String[] args) throws IOException {
        File file =new File("Student.txt");

        if (file.createNewFile()){
            System.out.println("File created successfully");

        }
        else {
            System.out.println("File already exists");
        }
    }
}
