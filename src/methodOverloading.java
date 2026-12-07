public class methodOverloading {
    int calculate(int a,int b){
        return a+b;
    }
    int calculate(int a ,int b, int c){
        return a+b+c;
    }
    double calculate(double a, double b){
        return a+b;
    }
    int calculate(int a){
        return a*a;
    }

    public static void main(String[] args) {
        methodOverloading obj = new methodOverloading();

        System.out.println(obj.calculate(10,4));
        System.out.println(obj.calculate(10,4,9));
        System.out.println(obj.calculate(3.9,2));
        System.out.println(obj.calculate(5));
    }
}
