public class GenericMethods {

    public static <T> void display(T value){
        System.out.println(value);
    }
    public static void main(String[] args) {

        display("tanu");
        display(102);
        display(25.5);

    }
}
