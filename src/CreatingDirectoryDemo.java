import java.io.File;
import java.io.IOException;

public class CreatingDirectoryDemo {
    public static void main(String[] args)throws IOException {
        File folder =new File("StudentData");
        if (folder.mkdir()){
            System.out.println("Directory created");
        }
        else {
            System.out.println("Directory already exists or creation failed");
        }
        File folder1 = new File("Data/Students/Java");

        if (folder1.mkdirs()){
            System.out.println("Created");
        }else {
            System.out.println("Already present or not created");
        }
    }
}
