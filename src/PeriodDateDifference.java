import java.time.LocalDate;
import java.time.Period;

public class PeriodDateDifference {
    public static void main(String[] args) {
        LocalDate dob= LocalDate.of(2002,5,11);
        LocalDate dob1=LocalDate.of(2002,6,12);
        LocalDate today =LocalDate.now();

        Period age =Period.between(dob,today);

        System.out.println("Years "+age.getYears());
        System.out.println("Months "+age.getMonths());
        System.out.println("Days "+age.getDays());


        System.out.println(today.plusDays(15));
        System.out.println(today.minusDays(11));
        System.out.println(today.plusMonths(3));
        System.out.println(today.plusYears(2));

    }
}
