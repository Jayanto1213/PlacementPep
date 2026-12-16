
interface DataProvider<T>{
    void dataSet(T value);

    T dataGet();

}
class StudentData<T> implements DataProvider<String>{

    private String value;

    @Override
    public void dataSet(String value){
        this.value = value;
    }
    @Override
    public String dataGet(){
        return value;
    }
}

public class GenericInterfacePractice {
    public static void main(String[] args) {

        StudentData sd=new StudentData();
        sd.dataSet("Jay");
        System.out.println(sd.dataGet());
        sd.dataSet("Tanu");
        System.out.println(sd.dataGet());
    }
}
