public class Java8TraditionalApproachToLambdaApproach {
    public static void main(String[] args) {
        Runnable r = new Runnable() {

            @Override
            public void run() {
                System.out.println("Hello Java");
            }
        };

        r.run();
    }
}
