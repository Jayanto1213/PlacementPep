
import java.util.ArrayList;
import java.util.Scanner;

// ================= MAIN CLASS =================

public class enericECommerceOrderManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Store<Product2<Integer, Double>> store = new Store<>();

        // Sample products
        store.addProduct(new Product2<>(101, "Laptop", 55000.0, 10));
        store.addProduct(new Product2<>(102, "Mouse", 750.0, 25));
        store.addProduct(new Product2<>(103, "Keyboard", 1500.0, 15));

        Customer<Integer> customer =
                new Customer<>(1, "Jay", "jay@gmail.com");

        Order<Integer, Product2<Integer, Double>> order =
                new Order<>(1001, customer, false);

        int choice;

        while (true) {

            System.out.println("\n===== E-COMMERCE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display Products");
            System.out.println("3. Search Product");
            System.out.println("4. Remove Product");
            System.out.println("5. Display Customer");
            System.out.println("6. Create Order");
            System.out.println("7. Add Product to Order");
            System.out.println("8. Calculate Order Total");
            System.out.println("9. Display Order");
            System.out.println("10. Update Order Status");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    if (store.isDuplicate(id)) {
                        System.out.println("Product ID already exists");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Stock: ");
                    int stock = sc.nextInt();

                    if (price < 0 || stock < 0) {
                        System.out.println("Invalid price or stock");
                        break;
                    }

                    store.addProduct(
                            new Product2<>(id, name, price, stock)
                    );
                    break;

                case 2:
                    store.displayProducts();
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    int searchId = sc.nextInt();

                    Product2<Integer, Double> found =
                            store.searchProduct(searchId);

                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    int removeId = sc.nextInt();

                    store.removeProduct(removeId);
                    break;

                case 5:
                    customer.displayCustomer();
                    break;

                case 6:
                    System.out.println("Order is already created.");
                    break;

                case 7:
                    System.out.print("Enter Product ID: ");
                    int productId = sc.nextInt();

                    Product2<Integer, Double> product =
                            store.searchProduct(productId);

                    if (product == null) {
                        System.out.println("Product not found");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    order.addProduct(product, quantity);
                    break;

                case 8:
                    System.out.println(
                            "Total Amount: Rs. " + order.calculateTotal()
                    );
                    break;

                case 9:
                    order.displayOrder();
                    break;

                case 10:
                    order.updateOrderStatus(true);
                    break;

                case 11:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}


// ================= PRODUCT CLASS =================

class Product2<T, U extends Number> {

    private T productId;
    private String productName;
    private U productPrice;
    private int productQuantity;

    public Product2(T productId, String productName,
                    U productPrice, int productQuantity) {

        if (productPrice.doubleValue() < 0 || productQuantity < 0) {
            throw new IllegalArgumentException("Invalid price or stock");
        }

        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productQuantity = productQuantity;
    }

    public T getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public U getProductPrice() {
        return productPrice;
    }

    public int getProductQuantity() {
        return productQuantity;
    }

    public void setProductId(T productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setProductPrice(U productPrice) {
        if (productPrice.doubleValue() < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.productPrice = productPrice;
    }

    public void setProductQuantity(int productQuantity) {
        if (productQuantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        this.productQuantity = productQuantity;
    }

    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + productPrice);
        System.out.println("Stock: " + productQuantity);
        System.out.println("-------------------------");
    }
}


// ================= CUSTOMER CLASS =================

class Customer<T> {

    private T customerId;
    private String customerName;
    private String customerEmail;

    public Customer(T customerId, String customerName,
                    String customerEmail) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
    }

    public T getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerId(T customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer Email: " + customerEmail);
    }
}


// ================= ORDER ITEM CLASS =================

class OrderItem<T extends Product2<?, ?>> {

    private T product;
    private int quantity;

    public OrderItem(T product, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive"
            );
        }

        this.product = product;
        this.quantity = quantity;
    }

    public T getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double calculateSubtotal() {
        return product.getProductPrice().doubleValue() * quantity;
    }

    public boolean isStockAvailable() {
        return product.getProductQuantity() >= quantity;
    }

    public boolean reduceStock() {

        if (isStockAvailable()) {
            product.setProductQuantity(
                    product.getProductQuantity() - quantity
            );
            return true;
        }

        return false;
    }
}


// ================= ORDER CLASS =================

class Order<T, U extends Product2<?, ?>> {

    private T orderId;
    private Customer<?> customer;
    private ArrayList<OrderItem<U>> orderItems;
    private boolean orderStatus;

    public Order(T orderId, Customer<?> customer,
                 boolean orderStatus) {

        this.orderId = orderId;
        this.customer = customer;
        this.orderStatus = orderStatus;
        this.orderItems = new ArrayList<>();
    }

    public T getOrderId() {
        return orderId;
    }

    public Customer<?> getCustomer() {
        return customer;
    }

    public ArrayList<OrderItem<U>> getOrderItems() {
        return new ArrayList<>(orderItems);
    }

    public boolean getOrderStatus() {
        return orderStatus;
    }

    // Add product to order
    public void addProduct(U product, int quantity) {

        if (orderStatus) {
            System.out.println("Order already confirmed");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be positive");
            return;
        }

        // Handle duplicate products
        for (OrderItem<U> item : orderItems) {

            if (item.getProduct().getProductId()
                    .equals(product.getProductId())) {

                int newQuantity = item.getQuantity() + quantity;

                if (product.getProductQuantity() < newQuantity) {
                    System.out.println("Insufficient stock");
                    return;
                }

                orderItems.remove(item);

                orderItems.add(new OrderItem<>(product, newQuantity));

                System.out.println("Product quantity updated in order");
                return;
            }
        }

        OrderItem<U> item = new OrderItem<>(product, quantity);

        if (item.isStockAvailable()) {
            orderItems.add(item);
            System.out.println("Product added to order");
        } else {
            System.out.println("Insufficient stock");
        }
    }

    // Calculate total
    public double calculateTotal() {

        double total = 0;

        for (OrderItem<U> item : orderItems) {
            total += item.calculateSubtotal();
        }

        return total;
    }

    // Display order
    public void displayOrder() {

        if (orderItems.isEmpty()) {
            System.out.println("Order is empty");
            return;
        }

        System.out.println("\n===== ORDER DETAILS =====");

        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getCustomerName());
        System.out.println("Status: " +
                (orderStatus ? "Confirmed" : "Pending"));

        for (OrderItem<U> item : orderItems) {

            item.getProduct().displayDetails();

            System.out.println("Ordered Quantity: " +
                    item.getQuantity());

            System.out.println("Subtotal: " +
                    item.calculateSubtotal());
        }

        System.out.println("Total: " + calculateTotal());
    }

    // Confirm order and reduce stock
    public void updateOrderStatus(boolean status) {

        if (status && !orderStatus) {

            if (orderItems.isEmpty()) {
                System.out.println("Cannot confirm an empty order");
                return;
            }

            // First validate every item
            for (OrderItem<U> item : orderItems) {

                if (!item.isStockAvailable()) {
                    System.out.println(
                            "Insufficient stock. Order not confirmed."
                    );
                    return;
                }
            }

            // Only after all checks pass, reduce stock
            for (OrderItem<U> item : orderItems) {
                item.reduceStock();
            }

            orderStatus = true;
            System.out.println("Order confirmed successfully");
        }

        else if (!status && orderStatus) {
            System.out.println(
                    "Confirmed orders cannot be cancelled in this version"
            );
        }

        else {
            orderStatus = status;
            System.out.println("Order status updated");
        }
    }
}


// ================= STORE CLASS =================

class Store<T extends Product2<?, ?>> {

    private ArrayList<T> products = new ArrayList<>();

    public void addProduct(T product) {

        if (isDuplicate(product.getProductId())) {
            System.out.println("Duplicate product ID");
            return;
        }

        products.add(product);
        System.out.println("Product added successfully");
    }

    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("Store is empty");
            return;
        }

        for (T product : products) {
            product.displayDetails();
        }
    }

    public T searchProduct(Object id) {

        for (T product : products) {

            if (product.getProductId().equals(id)) {
                return product;
            }
        }

        return null;
    }

    public void removeProduct(Object id) {

        T product = searchProduct(id);

        if (product != null) {
            products.remove(product);
            System.out.println("Product removed successfully");
        } else {
            System.out.println("Product not found");
        }
    }

    public boolean isDuplicate(Object id) {
        return searchProduct(id) != null;
    }

    public void checkStock(Object id) {

        T product = searchProduct(id);

        if (product != null) {
            System.out.println(
                    "Available stock: " + product.getProductQuantity()
            );
        } else {
            System.out.println("Product not found");
        }
    }
}
