public class EmployeeManagement {
    public static void main(String[] args) {
        Developer2 dev = new Developer2("Jay");

        dev.showName();
        dev.doWork();
        dev.calculateSalary();


    }
}
class Person3{
    String name;
    Person3(String name){
        this.name=name;
    }
    void showName(){
        System.out.println("Name : "+name);
    }
}
interface Work{
    void doWork();
}
interface Salary1{
    void calculateSalary();
}
class Developer2 extends Person3 implements Work,Salary1{
    Developer2(String name){
        super(name);
        this.salary=3000;
    }
    double salary;
    @Override
    public void doWork(){
        System.out.println("Developer is working");
    }
    @Override
    public void calculateSalary() {
        System.out.println("Salary : "+salary);
    }

}
