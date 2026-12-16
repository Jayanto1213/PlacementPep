public class GenericClass {
    public static void main(String[] args) {
        Box1<String> box1 =new Box1<>();
        box1.setValue("jay");

        System.out.println(box1.getValue());

        Box1<Integer> box2 =new Box1<>();
        box2.setValue(101);

        System.out.println(box2.getValue());
    }

}

class Box1<T>{
    T value;
    void setValue(T value){
        this.value=value;
    }
    T getValue(){
        return value;
    }
}
