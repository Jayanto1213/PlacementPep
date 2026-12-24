import java.io.File;

public class CheckFileDetailsDemo {
    public static void main(String[] args) {
        File file = new File("Student.txt");

        System.out.println("Exists: "+file.exists());
        System.out.println("Name: "+file.getName());
        System.out.println("Path: "+file.getAbsolutePath());
        System.out.println("Is file: "+file.isFile());
        System.out.println("Is directory: "+file.isDirectory());
        System.out.println("Size: "+file.length());
    }
}
