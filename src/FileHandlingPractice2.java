import java.io.*;

public class FileHandlingPractice2 {
    public static void main(String[] args) {
        int count=0;

        try(BufferedReader reader =new BufferedReader(new FileReader("employee.txt")))
        {
            String lines;

            while((lines=reader.readLine())!=null){
                System.out.println(lines);
                count++;
            }

            System.out.println("Total lines: "+count);
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
