public class Mthods {

    static int add(int a,int b){
        return a+b;
    }
    static int multiply(int a ,int b){
        return a*b;
    }
    static void hello(){
        System.out.println("Hello Java");
    }


    public static void main(String[] args) {
        int result = add(10,20);
        System.out.println(result);
        int result1= multiply(12,5);
        System.out.println(result1);
        hello();

    }
}
