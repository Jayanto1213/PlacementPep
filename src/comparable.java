import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class comparable {
    public static void main(String[] args) {
        List<Employee5> employees = new LinkedList<>();

        employees.add(new Employee5(101,"jay" )) ;
        employees.add(new Employee5(106,"jaya" )) ;
        employees.add(new Employee5(104,"jayan" )) ;

        Collections.sort(employees);


        for(Employee5 em:employees){
            System.out.println("ID : "+em.id+", "+"Name : "+em.name);
        }


    }
}
class Employee5 implements Comparable<Employee5>{
    int id;
    String name;
    Employee5(int id, String name){
        this.id= id;
        this.name=name;

    }
    @Override
    public int compareTo(Employee5 other){
        return Integer.compare(this.id,other.id);
    }
}
