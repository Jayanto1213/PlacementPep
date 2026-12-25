import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingPractice1 {
    public static void main(String[] args) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("employee.txt"))){

            writer.write("Name: Jayanto");
            writer.newLine();

            writer.write("Name: Tanu");
            writer.newLine();

            writer.write("Name: Isha");
            writer.newLine();

            writer.write("Name: Patel");
            writer.newLine();

            System.out.println("Names written successfully");
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
