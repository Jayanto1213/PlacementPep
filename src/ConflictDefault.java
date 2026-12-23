public class ConflictDefault {
    public static void main(String[] args) {

        Test obj =new Test();
        obj.show();
    }
}
interface A {
    default void show() {
        System.out.println("Interface A");
    }
}

interface B {
    default void show() {
        System.out.println("Interface B");
    }
}
class Test implements A, B {

//    @Override
//    public void show() {
//        System.out.println("Test class method");
//    }
    //if io want to display both
    @Override
    public void show(){
        A.super.show();
        B.super.show();
    }
}
