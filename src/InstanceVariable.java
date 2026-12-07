public class InstanceVariable {
    String name;
    int age;

    void displayDetails(){
        System.out.println("name : "+name);
        System.out.println("age  : "+age);
    }
    public static void main(String[] args) {
        InstanceVariable obj1=new InstanceVariable();
        obj1.name="JAY";
        obj1.age=24;

        InstanceVariable obj2 = new InstanceVariable();
        obj2.name="Tanu";
        obj2.age=24;

        obj2.displayDetails();
        System.out.println();
        obj1.displayDetails();

    }

}
