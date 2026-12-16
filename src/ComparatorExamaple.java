import java.util.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorExamaple {
    public static void main(String[] args) {
        List<Employee6> emp = new ArrayList<>();

        emp.add(new Employee6(101, "Tanu", 87000));
        emp.add(new Employee6(102, "patel", 72000));
        emp.add(new Employee6(103, "Jay", 47000));

        //creating comparator to set by name;
        Comparator<Employee6> sortByName = new Comparator<Employee6>() {

            @Override
            public int compare(Employee6 e1, Employee6 e2) {
                return e1.name.compareTo(e2.name);
            }
        };

        Collections.sort(emp, sortByName);

        System.out.println("Employees sorted by name:");

        for (Employee6 e : emp) {
            System.out.println(
                    e.id + " " + e.name + " " + e.salary);
        }
    }

}
class Employee6{
    int id;
    String name;
    double salary;

    Employee6(int id, String name, double salary){
        this.id = id;
        this.name=name;
        this.salary=salary;
    }

}
