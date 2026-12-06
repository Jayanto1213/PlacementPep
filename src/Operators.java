public class Operators {
    public static void main(String[] args) {


        //modulus operator
        int a =10;
        int b = 3;

        System.out.println(a%b);
        System.out.println(a/b);

        int c= 15;
        if(c%2==0) {
            System.out.println("even");
        }
        else {
            System.out.println("odd");

//            relational operator

            System.out.println(a>b);
            System.out.println(a<b);
            System.out.println(a==b);
            System.out.println(a!=b);

//            Logical operator

            int age =25;
            boolean hasDigree = true;

            System.out.println(age<=17 && hasDigree);
        }

//        Increment and decrement operators
        // pre dicrement

        int i = 10;
        int j = --i;
        System.out.println(i);
        System.out.println(j);

        //post dicrement
        int k = 10;
        int l = i--;
        System.out.println(k);
        System.out.println(l);

    }
}
