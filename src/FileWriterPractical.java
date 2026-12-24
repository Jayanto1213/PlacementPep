import java.io.FileWriter;
import java.io.IOException;

public class FileWriterPractical {
    public static void main(String[] args) {
        try(FileWriter writer = new FileWriter("Student.txt",true)){

            writer.write("\nStudent Name : Jayanto\n");
            writer.write("Course : B.Tech CSE\n");
            writer.write("University : LPU\n");
            writer.write("Graduated : 2026\n");

            writer.write("\nSkills: Java, SQL, DSA\n");

            System.out.println("Details updated successfully");

        }
        catch (IOException e){
            System.out.println("error writing file");
            e.printStackTrace();
        }
    }
}
