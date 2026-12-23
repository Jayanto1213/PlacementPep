import java.time.Duration;
import java.time.LocalTime;

public class DurationTimeDifference {
    public static void main(String[] args) {
        LocalTime today =LocalTime.now();
        LocalTime target =LocalTime.of(6,30);

        Duration duration=Duration.between(today,target);

        System.out.println(duration.toHours()+" Hours");
        System.out.println(duration.toMinutes()+ " Minutes");
    }
}
