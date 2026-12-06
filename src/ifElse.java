public class ifElse {
    public static void main(String[] args) {
        int age = 16;
        boolean haslicence = true;
        if(age>=18){
            if (haslicence){
                System.out.println("eligible to drive");
            }
            else {
                System.out.println("you should apply for the DL");
            }

        }
        else{
            System.out.println("not eligible to drive");
        }
    }
}
