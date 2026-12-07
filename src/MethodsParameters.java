public class MethodsParameters {
    public static void main(String[] args) {

        boolean result = isEligible(23);
        System.out.println(result);

    }

    static boolean isEligible(int age){

        return age>=18;
//        if (age>=18){
//           return true;
//        }
//        return  false;
    }
}
