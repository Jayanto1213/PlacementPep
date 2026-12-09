public class PaymentSystem {
    public static void main(String[] args) {
    UPIPayment pay=new UPIPayment();
    pay.makePayment(1500);
    pay.refund(500);
    }
}
interface OnlinePayment{
    void makePayment(double amount);
}
interface Refundable{
    void refund(double amount);
}
class UPIPayment implements OnlinePayment,Refundable{

    @Override
    public void makePayment(double amount){
        //this.amount=amount;  is not taken because here its not a instance variable.
        System.out.println("Payment successful: "+amount);
    }
    @Override
    public void refund(double amount){
        System.out.println("Refund successful: "+amount);
    }

}
