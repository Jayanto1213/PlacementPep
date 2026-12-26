public class ShopingCartInventory {
    public static void main(String[] args) {

        ProductInventory product = new ProductInventory();

        Thread purchase1 =new Thread(()->{
            product.purchase("Customer 1 ",7);
        });
        Thread purchase2 = new Thread(()->{
            product.purchase("Customer 2 ",5);
        });

        purchase2.start();
        purchase1.start();


        try{
            purchase1.join();
            purchase2.join();
            System.out.println("Shopping Done");
        }
        catch (InterruptedException e){
            System.out.println("Error in Cart.");
        }
    }
}

class ProductInventory{
    int stock=10;
    public void purchase(String customer, int quantity){
        synchronized (this){
            if(stock>=quantity){
                stock-=quantity;
                System.out.println("Customer name: "+customer);
                System.out.println("Purchased quantity: "+quantity);
                System.out.println("Available stock: "+stock);
            }
            else{
                System.out.println("Insufficient stock.");
            }
        }
    }
}
