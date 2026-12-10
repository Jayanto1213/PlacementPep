public class HypridInheritance {
    public static void main(String[] args) {
    SmartPhone1 phone=new SmartPhone1();
    phone.powerOn();
    phone.takePhoto1();
    phone.playMusic1();
    phone.makeCall();

    }
}
interface Camera1{
    void takePhoto1();
}
interface MusicPlayer1{
    void playMusic1();
}
class Device1{
    void powerOn(){
        System.out.println("Swithing On");
    }
}
class SmartPhone1 extends Device1 implements Camera1,MusicPlayer1{
    @Override
    public void takePhoto1(){
        System.out.println("Taking a Photo");

    }

    @Override
    public void playMusic1() {
        System.out.println("Playing a Music");
    }
    void makeCall(){
        System.out.println("Making a Call");
    }
}
