import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ParseStrignIntoDate {
    public static void main(String[] args) {
        String input ="11-05-2002";

        DateTimeFormatter format =DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date =LocalDate.parse(input,format);
        System.out.println(date);
    }
}
