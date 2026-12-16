import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorPractical {
    public static void main(String[] args) {

        List<Employee7> emp = new ArrayList<>();

        emp.add(new Employee7(101, "jay", 47000));
        emp.add(new Employee7(102, "Tanu", 87000));
        emp.add(new Employee7(103, "patel", 72000));


        Comparator<Employee7> sortByName = new Comparator<Employee7>() {

            @Override
            public int compare(Employee7 e1, Employee7 e2) {

                return Double.compare(e2.salary, e1.salary);
            }
        };

        Collections.sort(emp, sortByName);

        for (Employee7 e : emp) {
            System.out.println(
                    e.id + " " + e.name + " " + e.salary);


        }
    }
}

class Employee7{

    int id;
    String name;
    Double salary;

    Employee7(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;

    }


}
