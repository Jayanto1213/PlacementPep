import java.util.Optional;

public class EmployeeInformationSystem {
    public static void main(String[] args) {
        String empName=null;

        Optional<String>name =Optional.ofNullable(empName);
        String result =name.orElse("Guest");
        System.out.println("Employee Name: "+result);
    }

}
