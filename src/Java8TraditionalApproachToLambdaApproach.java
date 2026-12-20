public class Java8TraditionalApproachToLambdaApproach {
    public static void main(String[] args) {

            //traditional method
//        Runnable r = new Runnable() {
//            @Override
//            public void run() {
//                System.out.println("Hello Java");
//            }
//        };


        //Lambda approach
        Runnable r =()->{
            System.out.println("hello Java");
        };

        r.run();
    }
}
