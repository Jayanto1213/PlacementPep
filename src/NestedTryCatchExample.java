public class NestedTryCatchExample {
    public static void main(String[] args) {
        try{
            System.out.println("outer try Started");
            try{
                int result =10/0;
            }
            catch (ArithmeticException e){
                System.out.println("inner catch handled Exception");
            }
            System.out.println("outer try contuniued");
        }
        catch (Exception e){
            System.out.println("outer catch handled exception");
        }
        System.out.println("Program completed");
    }
}
