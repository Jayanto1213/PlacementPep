public class StaticAndFinal {
    public static void main(String[] args) {

        Student1 s1= new Student1("jay",101);
        Student1 s2 = new Student1("tanu",102);
        Student1 s3= new Student1("patel",103);

        s1.display();
        s2.display();
        s3.display();
    }
}
class Student1{
    static  int totalStudents = 0;
    final int rollNo;
    String name;
    Student1(String name,int rollNo){
        this.name=name;
        this.rollNo=rollNo;

        totalStudents++;

    }
    void display(){
        System.out.println("Name : "+name);
        System.out.println("rollNo : "+rollNo);
        System.out.println();
    }
}
