import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferReaderdemo {
    public static void main(String[] args) {
        try(BufferedReader bufferedReader=new BufferedReader(new FileReader("employee.txt"))){

            String line;

            while((line=bufferedReader.readLine())!=null){
                System.out.println(line);
            }

        }
        catch (IOException e){
            System.out.println("Error reading file");
            e.printStackTrace();
        }
    }
}
