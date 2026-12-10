
public class EmployeePayrollManagementSystem {
    public static void main(String[] args) {
        EmployeeFinal e1=new FullTimeEmployee(101,"Tanu Kumari",35000);
        EmployeeFinal e2= new PartTimeEmployee(102,"Jayanto Mahato",340,40);
        EmployeeFinal e3= new FullTimeEmployee(103,"Abhishek patel",40000);

        e1.display();
        System.out.println("Salary : "+e1.calculateSalary());
        System.out.println();

        e2.display();
        System.out.println("Salary : "+e2.calculateSalary());
        System.out.println();

        e3.display();
        System.out.println("Salary : "+e3.calculateSalary());
        System.out.println();

        System.out.println("Total Employee : "+EmployeeFinal.getTotalEmployees());

    }
}
abstract class EmployeeFinal{
    private final int employeeId;
    private String name;
    private static int totalEmployees = 0;

    EmployeeFinal(int employeeId,String name){
        this.employeeId=employeeId;
        this.name=name;

        totalEmployees++;
    }


    public int getEmployeeId(){
        return employeeId;
    }
    public String getName(){
        return name;
    }
    public static int getTotalEmployees(){
        return totalEmployees;
    }
    public void display(){
        System.out.println("Employee ID : "+employeeId);
        System.out.println("Name : "+name);
    }

    abstract double calculateSalary();

}

class FullTimeEmployee extends EmployeeFinal{

    private double monthlySalary;
    FullTimeEmployee(int employeeId,String name,double monthlySalary){
        super(employeeId,name);
        this.monthlySalary=monthlySalary;
    }

    @Override
    double calculateSalary(){
        return monthlySalary;

    }

}
class PartTimeEmployee extends EmployeeFinal{

    private  double hourlyrate;
    private double workHours;
    PartTimeEmployee(int employeeId,String name,double hourlyrate,double workHours){
        super(employeeId,name);
        this.hourlyrate=hourlyrate;
        this.workHours=workHours;
    }

    @Override
    public double calculateSalary(){
        return hourlyrate*workHours;
    }
}
