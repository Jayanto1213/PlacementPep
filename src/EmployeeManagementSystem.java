public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Developer d= new Developer("jay",0,4800);

        d.displayEmployeeDetails();
        d.calculateSalary();
    }
}
interface Employee2{
    void displayEmployeeDetails();
}
interface Salary{
    void calculateSalary();
}
class Developer implements Employee2,Salary{
    String name;
    double basicSalary;
    double bonus;

    Developer(String name,double basicSalary,double bonus){
        this.name=name;
        this.basicSalary=basicSalary;
        this.bonus=bonus;
    }

    private boolean isvalid(){
        return name!=null
                && !name.trim().isEmpty()
                &&Double.isFinite(basicSalary)
                &&Double.isFinite(bonus)
                &&basicSalary>=0
                &&bonus>=0;
//                &&bonus<=basicSalary;
    }

    @Override
    public void displayEmployeeDetails(){
        this.name=name;
        if (isvalid()){
            System.out.println("name : "+name);
            System.out.println("Basic Salary : "+basicSalary);
            System.out.println("bonus : "+bonus);
        }
        else{
            System.out.println("Invalid Employee Details!");
        }
//        else{
//            System.out.println("Invalid name Input!");
//        }
//        this.basicSalary=basicSalary;
//        if (basicSalary>=0){
//            System.out.println("Basic Salary : "+basicSalary);
//        }
//        else{
//            System.out.println("Invalid Salary Input!");
//        }
//        this.bonus=bonus;
//        if (bonus>=0 &&bonus<=basicSalary){
//            System.out.println("bonus : "+bonus);
//        }
//        else {
//            System.out.println("Bonus not br Greater then Salary.");
//        }
    }
    @Override
    public void calculateSalary(){
//        if ((bonus>=0&&bonus<=basicSalary)&&basicSalary>=0){
//            System.out.println("Total Salary : "+(basicSalary+bonus));
//
//        }
        if (isvalid()){
            double total=basicSalary+bonus;
            System.out.println("Total Slaary : "+total);
        }
        else {
            System.out.println("Cannot calculate salary. Invalid details!");
        }
    }
}
