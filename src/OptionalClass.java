import java.util.Optional;

public class OptionalClass {
    public static void main(String[] args) {
        Optional<String>name=Optional.of("jay");
        System.out.println(name.get());

//        without value Optional.ofNullable()

        String names =null;
        Optional<String> result =Optional.ofNullable(names);
        System.out.println(result);

        //Optional.empty()

        Optional<String> name1=Optional.empty();
        System.out.println(name1);


        System.out.println("======================Practice problem========================");
        Optional<String>java=Optional.of("java");
        System.out.println(java.get());

//        Optional<String> next=Optional.of(null);
//        System.out.println(next);

        Optional<String> nextTo=Optional.ofNullable(null);
        System.out.println(nextTo);

        System.out.println("==============isPresent()===============");
        Optional<String>java1=Optional.of("java");
        System.out.println(java.isPresent());

        Optional<String> next=Optional.empty();
        System.out.println(next.isPresent());

        System.out.println("++++++++++++++++++ifPresent()+++++++++++++++++++++++++");

        Optional<String>hello=Optional.of("Tanu");
        hello.ifPresent(n-> System.out.println(n));


        System.out.println("========================orElse()===========================");


        Optional<String>hellojii=Optional.ofNullable(null);
        String r=hellojii.orElse("Guest");
        System.out.println(r);


    }
}
