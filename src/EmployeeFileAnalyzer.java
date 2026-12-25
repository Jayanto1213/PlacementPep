import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class EmployeeFileAnalyzer {
    public static void main(String[] args) {
        try(BufferedReader reader =new BufferedReader(new FileReader("employee.txt"))){

            double totalSalary=0;
            double highestSalary =Double.NEGATIVE_INFINITY;
            String highestPaidEmployee="";
            int count =0;
            String line;
            System.out.println("Backend Employees: ");
                while((line = reader.readLine())!=null){
                    String[] data =line.split(",");

                    int id =Integer.parseInt(data[0]);
                    String name=data[1];
                    String department =data[2];
                    double salary =Double.parseDouble(data[3]);
                    totalSalary+=salary;

                    if (salary>highestSalary)
                    {
                        highestSalary=salary;
                        highestPaidEmployee=name;
                    }
                    count++;

                    if (department.equalsIgnoreCase("Backend")){
                        System.out.println(name+" "+salary);
                    }

                }

                if(count>0){
                    double averageSalary =totalSalary/count;
                    System.out.println("\nTotal employees: "+count);
                    System.out.println("Average salary: "+averageSalary);
                    System.out.println("Highest paid employee: "+highestPaidEmployee);
                    System.out.println("Highest salary: "+highestSalary);
                }
                else {
                    System.out.println("No employee record found");
                }

        }
        catch (IOException e){
            e.printStackTrace();
        }
    }
}
