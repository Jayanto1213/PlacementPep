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
    }
}
