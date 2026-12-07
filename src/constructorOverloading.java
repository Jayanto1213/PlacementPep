public class constructorOverloading {
    public static void main(String[] args) {
        Product d1=new Product();
        Product d2= new Product("Leather Jacket");
        Product d3= new Product("Hoodie",1099);
        Product d4= new Product("Jeans",1499,1);

        //Display the all constructors;
        d1.displayDetails();
        d2.displayDetails();
        d3.displayDetails();
        d4.displayDetails();

    }
}
class Product{
    String productName;
    double price;
    int quantity;

    //First constructor no Parameter
    Product(){
        productName= "Unknown";
        price=0;
        quantity=0;

    }

    //Second constructor One parameter
    Product(String productName){
        this.productName=productName;
        price=1299.45;
        quantity=1;
    }

    //Third constructor Two parameter
    Product(String productName,double price){
        this.productName=productName;
        this.price=price;
        quantity=2;
    }

    //Fourth constructor Three parameter
    Product(String productName,double price,int quantity){
        this.productName=productName;
        this.price=price;
        this.quantity=quantity;

    }
    void displayDetails(){
        System.out.println(productName);
        System.out.println(price);
        System.out.println(quantity);
        System.out.println();
    }
}
