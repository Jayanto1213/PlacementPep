
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderExercise2 {

    public static void main(String[] args) {

        int lineCount = 0;
        int wordCount = 0;

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("employee.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                lineCount++;

                String[] words = line.split("\\s+");

                for (String word : words) {
                    if (word.equalsIgnoreCase("Employee")) {
                        wordCount++;
                    }
                }
            }

            System.out.println("Total lines: " + lineCount);
            System.out.println("Employee occurrences: " + wordCount);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
