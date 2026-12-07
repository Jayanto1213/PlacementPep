public class MakingObject {

    static int add(int a,int b){
        return a+b;
    }
    void multiply(int a, int b){
        int result = a*b;
        System.out.println(result);
    }

    public static void main(String[] args) {
     int result= add(10,30);
        System.out.println(result);

        MakingObject obj= new MakingObject();
        obj.multiply(10,2);
    }

    //practical question



}
