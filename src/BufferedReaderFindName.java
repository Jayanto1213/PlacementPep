import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderFindName {
    public static void main(String[] args) {

        String searchName="Jayanto";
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
            if (!found){
                System.out.println("Employee not found");
            }
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}
