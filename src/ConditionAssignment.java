import java.util.*;

public class ConditionAssignment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks;
        System.out.println("Enter the total marks obtain : ");
        marks=sc.nextInt();

        if(marks<=100 && marks>=0){
            if(marks>=90){
                System.out.println("Grade A");
            }
            else if (marks>=80){
                System.out.println("Grade B");
            }
            else if (marks>=70){
                System.out.println("Grade C");
            }
            else if (marks>=60){
                System.out.println("Grade D");
            }
            else {
                System.out.println("Fail");
            }

        }
        else{
            System.out.println("invalid Input of marks,\nTry again!!");
        }

    }
}
