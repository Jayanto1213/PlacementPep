
import java.util.ArrayList;
import java.util.Scanner;

public class GenericECommerceOrderManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Store<Product2<Integer, Double>> store = new Store<>();

        store.addProduct(new Product2<>(101, "Laptop", 55000.0, 10));
        store.addProduct(new Product2<>(102, "Mouse", 750.0, 25));
        store.addProduct(new Product2<>(103, "Keyboard", 1500.0, 15));
        store.addProduct(new Product2<>(104, "Iron", 750.0, 61));

        Customer<Integer> customer =
                new Customer<>(1, "jay", "jay@gmail.com");

        Order<Integer, Product2<Integer, Double>> order =
                new Order<>(10003, customer, false);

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
            int choice = sc.nextInt();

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

                    try {
                        store.addProduct(
                                new Product2<>(id, name, price, stock)
                        );
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }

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

                    System.out.println("Order already created");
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

                    System.out.print("Enter Discount Percentage: ");
                    double discountPercent = sc.nextDouble();

                    try {

                        order.addProduct(
                                product,
                                quantity,
                                discountPercent
                        );

                    } catch (IllegalArgumentException e) {

                        System.out.println(e.getMessage());
                    }

                    break;

                case 8:

                    System.out.println("\n===== BILL SUMMARY =====");

                    System.out.println(
                            "Original Total: "
                                    + order.calculateOriginalTotal()
                    );

                    System.out.println(
                            "Total Discount: "
                                    + order.calculateTotalDiscount()
                    );

                    System.out.println(
                            "Final Payable Amount: "
                                    + order.calculateTotal()
                    );

                    break;

                case 9:

                    order.displayOrder();
                    break;

                case 10:

                    order.updateOrderstatus(true);
                    break;

                case 11:

                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}

interface Discountable {

    double applyDiscount(double price);
}

class PercentageDiscount implements Discountable {

    private final double discountPercent;

    public PercentageDiscount(double discountPercent) {

        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException(
                    "Discount must be between 0% and 100%"
            );
        }

        this.discountPercent = discountPercent;
    }

    @Override
    public double applyDiscount(double price) {

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative"
            );
        }

        return price * (1 - discountPercent / 100.0);
    }

    public double getDiscountPercent() {

        return discountPercent;
    }
}

class Product2<T, U extends Number> {

    private T productId;
    private String productName;
    private U productPrice;
    private int productQuantity;

    public Product2(
            T productId,
            String productName,
            U productPrice,
            int productQuantity
    ) {

        if (productPrice.doubleValue() < 0 || productQuantity < 0) {
            throw new IllegalArgumentException(
                    "Invalid price or stock"
            );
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
        System.out.println("Product Price: " + productPrice);
        System.out.println("Product Quantity: " + productQuantity);
    }
}

class Customer<T> {

    private T customerId;
    private String customerName;
    private String customerEmail;

    public Customer(
            T customerId,
            String customerName,
            String customerEmail
    ) {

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

class OrderItem<T extends Product2<?, ?>> {

    private T product;
    private int quantity;
    private Discountable discountable;

    public OrderItem(
            T product,
            int quantity,
            Discountable discountable
    ) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive"
            );
        }

        this.product = product;
        this.quantity = quantity;
        this.discountable = discountable;
    }

    public T getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Invalid quantity");
        }

        this.quantity = quantity;
    }

    public double calculateOriginalSubtotal() {

        return product.getProductPrice().doubleValue() * quantity;
    }

    public double calculateDiscountedSubtotal() {

        return discountable.applyDiscount(
                calculateOriginalSubtotal()
        );
    }

    public double calculateDiscount() {

        return calculateOriginalSubtotal()
                - calculateDiscountedSubtotal();
    }

    public boolean isStockavailable() {

        return product.getProductQuantity() >= quantity;
    }

    public boolean reduceStock() {

        if (isStockavailable()) {

            product.setProductQuantity(
                    product.getProductQuantity() - quantity
            );

            return true;
        }

        return false;
    }
}

class Order<T, U extends Product2<?, ?>> {

    private T orderId;
    private Customer<?> customer;
    private ArrayList<OrderItem<U>> orderItems;
    private boolean orderStatus;

    public Order(
            T orderId,
            Customer<?> customer,
            boolean orderStatus
    ) {

        this.orderId = orderId;
        this.customer = customer;
        this.orderItems = new ArrayList<>();
        this.orderStatus = orderStatus;
    }

    public T getOrderId() {
        return orderId;
    }

    public Customer<?> getCustomer() {
        return customer;
    }

    public ArrayList<OrderItem<U>> getOrderList() {
        return orderItems;
    }

    public boolean getOrderStatus() {
        return orderStatus;
    }

    public void addProduct(
            U product,
            int quantity,
            double discountPercent
    ) {

        if (orderStatus) {
            System.out.println("Order already confirmed");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Quantity must be positive");
            return;
        }

        PercentageDiscount discount =
                new PercentageDiscount(discountPercent);

        for (OrderItem<U> item : orderItems) {

            if (item.getProduct().getProductId()
                    .equals(product.getProductId())) {

                int newQuantity = item.getQuantity() + quantity;

                if (product.getProductQuantity() < newQuantity) {
                    System.out.println("Insufficient stock");
                    return;
                }

                item.setQuantity(newQuantity);

                System.out.println("Product quantity updated");
                return;
            }
        }

        OrderItem<U> item =
                new OrderItem<>(product, quantity, discount);

        if (item.isStockavailable()) {

            orderItems.add(item);
            System.out.println("Product added to order");

        } else {

            System.out.println("Insufficient stock");
        }
    }

    public double calculateOriginalTotal() {

        double total = 0;

        for (OrderItem<U> item : orderItems) {
            total += item.calculateOriginalSubtotal();
        }

        return total;
    }

    public double calculateTotalDiscount() {

        double discount = 0;

        for (OrderItem<U> item : orderItems) {
            discount += item.calculateDiscount();
        }

        return discount;
    }

    public double calculateTotal() {

        double total = 0;

        for (OrderItem<U> item : orderItems) {
            total += item.calculateDiscountedSubtotal();
        }

        return total;
    }

    public void displayOrder() {

        if (orderItems.isEmpty()) {
            System.out.println("Order is empty");
            return;
        }

        System.out.println("\n===== ORDER DETAILS =====");

        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getCustomerName());

        System.out.println(
                "Status: " + (orderStatus ? "Confirmed" : "Pending")
        );

        for (OrderItem<U> item : orderItems) {

            item.getProduct().displayDetails();

            System.out.println("Order Quantity: " + item.getQuantity());

            System.out.println(
                    "Original Subtotal: "
                            + item.calculateOriginalSubtotal()
            );

            System.out.println(
                    "Discount Amount: "
                            + item.calculateDiscount()
            );

            System.out.println(
                    "Discounted Subtotal: "
                            + item.calculateDiscountedSubtotal()
            );

            System.out.println("-------------------------");
        }

        System.out.println("\n===== BILL SUMMARY =====");

        System.out.println(
                "Original Total: " + calculateOriginalTotal()
        );

        System.out.println(
                "Total Discount: " + calculateTotalDiscount()
        );

        System.out.println(
                "Final Payable Amount: " + calculateTotal()
        );
    }

    public void updateOrderstatus(boolean status) {

        if (status && !orderStatus) {

            if (orderItems.isEmpty()) {
                System.out.println("Cannot confirm an empty order");
                return;
            }

            for (OrderItem<U> item : orderItems) {

                if (!item.isStockavailable()) {
                    System.out.println(
                            "Insufficient stock. Order not confirmed"
                    );
                    return;
                }
            }

            for (OrderItem<U> item : orderItems) {
                item.reduceStock();
            }

            orderStatus = true;

            System.out.println("Order confirmed successfully");

        } else if (!status && orderStatus) {

            System.out.println(
                    "Confirmed order cannot be canceled"
            );

        } else {

            orderStatus = status;
            System.out.println("Order status updated");
        }
    }
}

class Store<T extends Product2<?, ?>> {

    private ArrayList<T> products = new ArrayList<>();

    public void addProduct(T product) {

        products.add(product);
        System.out.println("Product added successfully");
    }

    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("Stock is empty");
            return;
        }

        for (T product : products) {
            product.displayDetails();
            System.out.println("-------------------------");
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

    public boolean isDuplicate(Object id) {

        return searchProduct(id) != null;
    }
}
