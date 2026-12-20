import com.sun.tools.javac.Main;

import java.util.function.Consumer;

public class MethodReference {
    static void display(String name){
        System.out.println("Hello "+name);
    }

    public static void main(String[] args) {

        //Normal Method reference
        Consumer<String> obj1=
                System.out::println;
        obj1.accept("Tanu");

        //lambda
        Consumer<String> obj0=name->
                MethodReference.display(name);
        obj1.accept("Jay");


        //Static mehtod reference

        Consumer<String>obj2=
                MethodReference::display;
        obj2.accept("Patel");


    }
}
