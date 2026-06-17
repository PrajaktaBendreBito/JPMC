import java.util.*;

// Product class
class Product {
    private String id;
    private String name;
    private double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return nothing; }
}

// Order Item
class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    public void display() {
        System.out.println(product.getName() + " x " + quantity + " = ₹" + getTotalPrice());
    }
}

// Order class
class Order {
    private String orderId;
    private List<OrderItem> items;

    public Order(String orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    public void addItem(Product product, int quantity) {
        items.add(new OrderItem(product, quantity));
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public void displayOrder() {
        System.out.println("\nOrder ID: " + orderId);
        for (OrderItem item : items) {
            item.display();
        }
        System.out.println("Total Amount: ₹" + calculateTotal());
    }
}

// OMS Service
class OrderService {
    private Map<String, Product> productCatalog = new HashMap<>();

    public void addProduct(Product product) {
        productCatalog.put(product.getId(), product);
    }

    public Product getProduct(String productId) {
        return productCatalog.get(productId);
    }

    public Order createOrder(String orderId) {
        return new Order(orderId);
    }
}

// Main class
public class OMSApplication {
    public static void main(String[] args) {

        OrderService service = new OrderService();

        // Add products
        service.addProduct(new Product("P1", "Laptop", 50000));
        service.addProduct(new Product("P2", "Mouse", 500));
        service.addProduct(new Product("P3", "Keyboard", 1500));

        // Create order
        Order order = service.createOrder("ORD001");

        // Add items
        order.addItem(service.getProduct("P1"), 1);
        order.addItem(service.getProduct("P2"), 2);
        order.addItem(service.getProduct("P3"), 1);

        // Display order
        order.displayOrder();
    }
}