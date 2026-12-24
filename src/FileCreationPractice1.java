import java.io.File;
import java.io.IOException;

public class FileCreationPractice1 {
    public static void main(String[] args)throws IOException {
        File file = new File("employee.txt");

        if (file.createNewFile()){
            System.out.println("File created successfully");
        }else{
            System.out.println("not created");
        }

        System.out.println("Name : "+file.getName());
        System.out.println("Path  : "+file.getAbsolutePath());
        System.out.println("Is exists : "+file.exists());
        System.out.println("Is file : "+file.isFile());
        System.out.println("Size : "+file.length());
    }
}
