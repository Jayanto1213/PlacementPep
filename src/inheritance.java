public class inheritance {
    public static void main(String[] args) {
        dog d1=new dog();
        d1.bark();
        d1.eat();;
        d1.sleep();
    }
}
class Animal{
    void eat(){
        System.out.println("the dog is eating");
    }
    void sleep(){
        System.out.println("the dog is sleeping");
    }
}
class dog extends Animal{
    void bark(){
        System.out.println("the animal is barking");
    }
}
