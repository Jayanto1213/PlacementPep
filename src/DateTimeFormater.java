import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateTimeFormater {
    public static void main(String[] args) {

        LocalDate today =LocalDate.now();
        System.out.println(today);


        LocalDate date =LocalDate.now();

        DateTimeFormatter formater=DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formatDate =date.format(formater);
        System.out.println(formatDate);

    }
}
