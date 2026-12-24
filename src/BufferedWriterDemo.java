import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterDemo {
    public static void main(String[] args) {
        try(BufferedWriter writer =new BufferedWriter(new FileWriter("employeeDetails.txt",true))){

            writer.write("Employee Name: Jayanto");
            writer.newLine();

            writer.write("Employee ID: 101");
            writer.newLine();

            writer.write("Department: IT");
            writer.newLine();

            writer.write("Salary: 45000");
            writer.newLine();

            System.out.println("Employee details saved successfully");
        }
        catch (IOException e){
            System.out.println("Error writing file");
            e.printStackTrace();
        }
    }
}
