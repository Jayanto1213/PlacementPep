public class Encapsulation {
    public static void main(String[] args) {
        Employee e1= new Employee();
        e1.setName("Jay");
        e1.setSalary(87000);
        e1.setAge(24);
        System.out.println(e1.getName());
        System.out.println(e1.getSalary());
        System.out.println(e1.getAge());
        System.out.println();
        e1.setAge(-10);
    }

}
class Employee{
    private String name;
    private double salary;
    private int age;

    public void setName(String name){
        if (name!=null&&!name.trim().isEmpty()){
            this.name=name;
        }
        else {
            System.out.println("Invalid name input!!");
        }
    }
    public String getName(){
        return name;
    }
    public void setSalary(double salary) {
        if (salary>=0){
            this.salary=salary;
        }
        else {
            System.out.println("Invalid salary input!!");
        }
    }
    public double getSalary(){
        return salary;
    }
    public void setAge(int age){
        if(age>0){
            this.age=age;
        }
        else {
            System.out.println("invalid age input!!");
        }

    }
    public int getAge(){
        return age;
    }
}
