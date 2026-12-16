public class GenericPractical {
    public static void main(String[] args) {
        GenericBox<String> box1 = new GenericBox<>();
        GenericBox<Integer> box2 = new GenericBox<>();

        box1.setValue("Tanu");
        box2.setValue(102);
        System.out.println(box2.getValue()+ " : "+box1.getValue());

        box1.setValue("Jay");
        box2.setValue(101);
        System.out.println(box2.getValue()+ " : "+box1.getValue());
    }
}

class GenericBox<T>{
   private T value;

    void setValue(T value){
        this.value=value;
    }
    T getValue(){
        return value;
    }

}
