public class Hierarchicalinheritance {
    public static void main(String[] args) {
        Car c= new Car();
        c.setVehicleDetails("Suzuki",300);
        c.setCarDetails("baleno","petrol");

        c.displayVehicleDetails();
        c.displayCarDetails();

        System.out.println("-----------------------------------------------");

        bike b=new bike();
        b.setVehicleDetails("Yhamaha",320);
        b.setEngineCC(1000);

        b.displayVehicleDetails();
        b.displayEngineCCDetails();

    }
}
class Vehicle{
    String Brand;
    int Speed;
    void setVehicleDetails(String Brand, int Speed){
        this.Brand=Brand;
        this.Speed=Speed;
    }
    void displayVehicleDetails(){
        System.out.println("Vehicle Brand Name : "+Brand);
        System.out.println("Speed limit : "+Speed);
    }
}
class Car extends Vehicle{

    String Model;
    String FuelType;
    void setCarDetails(String Fueltye, String Model){
        System.out.println("Car Details");
        this.Model=Model;
        this.FuelType=Fueltye;
    }
    void displayCarDetails(){
        System.out.println("Model : "+Model);
        System.out.println("FuelType : "+FuelType);
    }
}
class bike extends Vehicle{
    int engineCC;
    void setEngineCC(int engineCC){
        System.out.println("Bike Details");
        this.engineCC=engineCC;
    }
    void displayEngineCCDetails(){
        System.out.println("EngineCC : "+engineCC);
    }
}
