import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DatetimePractice {
    public static void main(String[] args) {
        LocalDate date= LocalDate.of(2026,12,25);
        LocalDate newDate =date.plusDays(10);
        System.out.println(newDate);
        DateTimeFormatter format =DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formatted =newDate.format(format);
        System.out.println(formatted);
    }
}
