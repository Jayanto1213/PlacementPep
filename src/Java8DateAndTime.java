import java.time.LocalDate;
import java.time.*;

public class Java8DateAndTime {
    public static void main(String[] args) {
        LocalDate today=LocalDate.now();
        System.out.println(today);


        LocalDate dob=LocalDate.of(2002,5,11);
        System.out.println(dob);

        LocalTime time= LocalTime.now();
        System.out.println(time);

        LocalTime t =LocalTime.of(14,32);
        System.out.println(t);

        LocalDateTime  dateTime =LocalDateTime.now();
        System.out.println(dateTime);


    }
}
