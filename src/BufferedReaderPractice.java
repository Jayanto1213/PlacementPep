import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderPractice {
    public static void main(String[] args) {
        int count=0;

        String searchName="Salary";
        boolean found =false;

        try(BufferedReader bufferedReader=new BufferedReader(new FileReader("employee.txt")))
        {

            String line;

            while((line=bufferedReader.readLine())!=null){
                if (line.contains(searchName)){
                    found=true;
                    System.out.println("Match found: "+line);
                }
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
