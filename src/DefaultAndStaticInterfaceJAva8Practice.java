public class DefaultAndStaticInterfaceJAva8Practice {
    public static void main(String[] args) {

        UPIPayments upi=new UPIPayments();
        upi.pay(1500);
        upi.showResipt();
        Payment.paymentInfo();

    }
}
interface Payment{
    void pay(double amount);

    default void showResipt(){
        System.out.println("Payment receipt generated");
    }
    static void paymentInfo(){
        System.out.println("Welcome to the payment status");
    }
}

class UPIPayments implements Payment{




    @Override
    public  void pay(double amount){
        System.out.println("Payment amount : "+amount);
    }
}
