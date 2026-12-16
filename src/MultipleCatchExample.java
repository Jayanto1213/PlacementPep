public class MultipleCatchExample {
    public static void main(String[] args) {
        try{
            int[] arr ={10,30,50,40};
            int result = arr[5]/0;
            System.out.println(result);
        }
        catch (ArithmeticException e){
            System.out.println("Cannot divide by Zero.");
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Array input !!");
        }
        System.out.println("Program completed");
    }
}
