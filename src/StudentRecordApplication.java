//import java.io.*;
//import java.util.Scanner;
//
//class InvalidStudentDataException extends Exception{
//    public InvalidStudentDataException(String message){
//        super(message);
//    }
//
//}
//abstract class Person{
//    private String name;
//    private int age;
//
//    public Person(String name,int age) throws InvalidStudentDataException{
//        setName(name);
//        setAge(age);
//    }
//    public String getName(){
//        return name;
//    }
//    public int getAge(){
//        return age;
//    }
//    public void setName(String name) throws InvalidStudentDataException{
//        if(name==null || name.trim().isEmpty()){
//            throw new InvalidStudentDataException("name cannot be Empty.");
//        }
//        this.name=name;
//    }
//    public void setAge(int age) throws InvalidStudentDataException{
//        if (age<5 || age>100){
//            throw new InvalidStudentDataException("Age must be between 5 to 100.");
//        }
//        this.age=age;
//    }
//    public abstract String getDetails();
//
//}
//class Student extends person{
//    private int rollNo;
//    private double marks;
//
//    public Student(String name,int age,int rollNo,double marks) throws InvalidStudentDataException{
//        super(name,age);
//        setRollNo(rollNo);
//        setMarks(marks);
//    }
//
//    public int getRollNo() {
//        return rollNo;
//    }
//    public double getMarks(){
//        return marks;
//    }
//    public void setRollNo(int rollNo) throws InvalidStudentDataException{
//        if(rollNo<=0){
//            throw new InvalidStudentDataException("Roll no must be Positive no: " ) ;
//
//        }
//        this.rollNo= rollNo;
//    }
//    public void setMarks(double marks) throws InvalidStudentDataException{
//        if (marks>0 &&marks<100){
//            throw new InvalidStudentDataException("Marks must be between 0 - 100 .");
//        }
//        this.marks=marks;
//    }
//    @Override
//    public  String getDetails(){
//        return "Roll No : "+rollNo
//                +"Name : "+name
//                +"Age : "+age
//                +"Marks : "+marks;
//    }
//
//}
////file handling class
//
//class StudentFileService{
//    private final String fileName;
//
//    public StudentFileService(String fileName){
//        this.fileName=fileName;
//    }
//
//    public void saveStudent(Student student)throws IOException{
//        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName,true))){
//            writer.write(student.getDetails());
//            writer.newLine();
//        }
//    }
//
//    public void readStudents()throws IOException{
//        try(BufferedReader reader =new BufferedReader(new FileReader(fileName))){
//            String line;
//
//            System.out.println("\n ----Saved Student Details-----");
//            while ((line= reader.readLine())!=null){
//                System.out.println(line);
//            }
//        }
//    }
//    public void writeHeading()throws IOException{
//        try(BufferedWriter writer =new BufferedWriter(new FileWriter(fileName,false))){
//            writer.write("Student records");
//            writer.newLine();
//        }
//    }
//}
//
//public class StudentRecordApplication {
//    public static void main(String[] args) {
//
//        Scanner sc =new Scanner(System.in);
//        StudentFileService fileService= new StudentFileService("Student.txt");
//
//        try{
//            fileService.writeHeading();
//            System.out.print("Enter student name: ");
//            String name = sc.nextLine();
//
//            System.out.print("Enter age: ");
//            int age = Integer.parseInt(sc.nextLine());
//
//            System.out.print("Enter roll number: ");
//            int rollNo = Integer.parseInt(sc.nextLine());
//
//            System.out.print("Enter marks (0-100): ");
//            double marks = Double.parseDouble(sc.nextLine());
//
//            Student student = new Student(name,age,rollNo,marks);
//
//            Person person = student;
//
//            System.out.println("\nStudent created successfully:");
//            System.out.println(person.getDetails());
//
//            fileService.saveStudent(student);
//
//            System.out.println("Student record saved to students.txt");
//
//            fileService.readStudents();
//
//        }
//        catch (InvalidStudentDataException e) {
//            System.out.println("Invalid student data: "
//                    + e.getMessage());
//
//        } catch (NumberFormatException e) {
//            System.out.println("Please enter valid numeric values.");
//
//        } catch (FileNotFoundException e) {
//            System.out.println("File could not be found: "
//                    + e.getMessage());
//
//        } catch (IOException e) {
//            System.out.println("File I/O error: "
//                    + e.getMessage());
//        }
//        finally {
//            sc.close();
//            System.out.println("\nApplication finished.");
//        }
//        }
//}
