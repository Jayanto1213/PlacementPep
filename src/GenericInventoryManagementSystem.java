import java.util.ArrayList;
import java.util.Scanner;

public class GenericInventoryManagementSystem {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Inventory<Product1<Integer,Double>> inventory =new Inventory<>();

        inventory.addProduct(
                new Product1<>(101,"laptop",95000.00,5));
        inventory.addProduct(
                new Product1<>(102,"phone",75000.00,3));
        inventory.addProduct(
                new Product1<>(103,"camera",55000.00,2));
        inventory.addProduct(
                new Product1<>(105,"tv",105000.00,1));
        inventory.addProduct(
                new Product1<>(104,"monitor",35000.00,7));

        int choice;

        while (true){
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Remove Product by ID");
            System.out.println("5. Count Total Products");
            System.out.println("6. Exit");

            choice=sc.nextInt();

            switch (choice){
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id =sc.nextInt();
                    if(inventory.isDuplicate(id)){
                        System.out.println("Product ID already exists");
                        return;
                    }
                    sc.nextLine();

                    System.out.print("Enter product name");
                    String name = sc.nextLine();

                    System.out.print("Enter product price");
                    double price = sc.nextDouble();

                    System.out.print("Enter product quantity");
                    int quantity=sc.nextInt();

                    Product1<Integer,Double> newProduct =new Product1<>(id,name,price,quantity);
                    inventory.addProduct(newProduct);
                    break;

                case 2:
                    inventory.displayProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID :");
                    int searchId =sc.nextInt();
                    inventory.searchProduct(searchId);

                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int removeId = sc.nextInt();

                    inventory.removeProduct(removeId);
                    break;

                case 5:
                    inventory.productCount();
                    return;

                case 6:
                    System.out.println("Exiting Inventory system");
                    sc.close();
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        }


    }
}

class Product1<T,U>{
    private T productId;
    private String productName;
    private U price;
    private int quantity;

    public Product1(T productId,String productName,U price,int quantity){
        this.productId=productId;
        this.productName=productName;
        this.price =price;
        this.quantity=quantity;
    }

    public T getProductId(){
        return productId;
    }
    public String getProductName(){
        return productName;
    }
    public U getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setProductName(){
        this.productName=productName;
    }
    public void setPrice(){
        this.price=price;
    }
    public void setQuantity(){
        this.quantity=quantity;
    }
    public void displayProduct(){
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("---------------------------");
    }
}
class Inventory<T>{

    private ArrayList<T> products = new ArrayList<>();


    public void addProduct(T product){
        products.add(product);
        System.out.println("Product added successfully");
    }
    public void displayProducts(){
        if(products.isEmpty()){
            System.out.println("Inventory is empty");
            return;
        }
        for(T product : products){
            ((Product1<?, ?>)product).displayProduct();
        }
    }
    public void searchProduct(int id){
        for (T item : products){
            Product1<?,?>product=(Product1<?,?>)item;
            if (product.getProductId().equals(id)){
                System.out.println("Product found");
                product.displayProduct();
                return;
            }
        }
        System.out.println("Product not found");

    }
    public void removeProduct(int id){
        for(int i=0;i<products.size();i++){

            Product1<?,?>product = (Product1<?, ?>)products.get(i);
            if(product.getProductId().equals(id)){
                products.remove(i);
                System.out.println("Product removed successfully");
                return;
            }
        }
        System.out.println("Product not found");
    }
    public boolean isDuplicate(int id){
        for (T item : products){
            Product1<?,?> product=(Product1<?,?>)item;
            if(product.getProductId().equals(id)){
                return true;
            }
        }
        return false;
    }
    public void productCount(){
        System.out.println("Total product : "+products.size());
    }
}
