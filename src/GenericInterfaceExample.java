
interface Container<T>{
    void setValues(T value);

    T getValues();
}

class MyContainer<T> implements Container<T>{

    private T value;

    @Override
    public void setValues(T value){
        this.value= value;
    }

    @Override
    public T getValues(){
        return value;
    }
}
public class GenericInterfaceExample {
    public static void main(String[] args) {

        MyContainer<String> box1 = new MyContainer<>();
        MyContainer<Integer> box2 = new MyContainer<>();

        box2.setValues(11);
        box1.setValues("Tanu");

        System.out.println(box2.getValues()+" : "+box1.getValues());
    }
}
