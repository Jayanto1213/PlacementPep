import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterDemo {
    public static void main(String[] args) throws IOException {
        try(FileWriter writer = new FileWriter("employee.txt",true)) {

            writer.write("\nEmployee Name : Jayanto\n");
            writer.write("Employee ID: 101\n");
            writer.write("Department: IT\n");
            writer.write("Salary: 45000\n");

            writer.write("New Employee: Tanu\n");

            writer.write("New Employee: isha\n");

            System.out.println("Data witten successfully");
        }
        catch (IOException e){
            System.out.println("error writing file");
            e.printStackTrace();
        }


    }
}
