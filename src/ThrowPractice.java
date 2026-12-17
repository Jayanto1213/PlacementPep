public class ThrowPractice {
    public static void main(String[] args) {
        try{
            throw new ArithmeticException("Invalid claculation");
        }
        catch(ArithmeticException e){
            System.out.println("Exception Handled");
        }
        System.out.println("Program completed");
    }
}
