class employe {
    String name;
    int EmployID;
    double salary;

    employe(String n, int i, double s) {
        this.name = n;
        this.EmployID = i;
        this.salary = s;

    }

    void displayDetails() {
        System.out.println("name : " + name);
        System.out.println("EmployID : " + EmployID);
        System.out.println("salary : " + salary);

    }
}
    public class practicalConstructor {

    public static void main(String[] args) {
        employe obj = new employe("JAY",543,34554);
        employe obj1=new employe("TANU",453,34555);
        obj.displayDetails();
        System.out.println();
        obj1.displayDetails();
    }
}
