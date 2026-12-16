
interface DataProvider<T>{
    void dataSet(T value);

}
class StudentData<T> implements DataProvider<String>{



    @Override
    public void dataSet(String value){
        System.out.println(value);
    }
}

public class GenericInterfacePractice {
    public static void main(String[] args) {

        StudentData sd=new StudentData();
        sd.dataSet("Jay");
        sd.dataSet("Tanu");
    }
}
