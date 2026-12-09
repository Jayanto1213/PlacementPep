public class practicalInheritance {
    public static void main(String[] args) {
        Manager m1=new Manager();
        m1.setPersonDetails("Tanu",24);
        m1.displayEmployeeDetails(234);
        m1.displayManagerDetails(45000);
    }
}
class person{
    String name;
    int age;
    void setPersonDetails(String name, int age){
        this.name=name;

        this.age=age;
    }
    void displayPersonDetails(){
        System.out.println("name: "+name);
        System.out.println("age: "+age);
    }
}
class employeee extends person{
    int employeeID;

    void displayEmployeeDetails(int employeeID){
        this.employeeID=employeeID;
        System.out.println("employee ID : "+employeeID);

    }
}
class Manager extends employeee{
    double salary;
    void displayManagerDetails(double salary){
        this.salary=salary;
        System.out.println("Salary : "+salary);
    }
}
