// SoC - Separation of Concerns
//
// What:    Keep different kinds of work in different places.
//          A "concern" is one kind of work, like validation or saving data.
// Why:     You can change or test one kind of work without touching the others.
// Spot it: One method checks input, calculates, saves and sends emails.
// Fix:     Give each kind of work its own class, and let one class call them in order.
//
// SoC vs SRP:
// SoC asks "what kind of work is this?" and applies to methods, classes, layers and whole systems.
// SRP asks "what would make this class change?" and applies to a class or module.

// BAD EXAMPLE: 1 method does 4 different kinds of work.
class OrderService {
    void placeOrder(String item, int quantity, double price) {
        // Concern 1: validation
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        // Concern 2: pricing
        double totalCost = quantity * price;
        System.out.println("Placing order for " + quantity + " " + item + "(s) at a total cost of $" + totalCost);

        // Concern 3: database
        System.out.println("Saving order to database...");

        // Concern 4: notification
        System.out.println("Sending order confirmation email...");
    }
}

// GOOD EXAMPLE: each concern has its own class.

// Only holds order data
class Order {
    private final String item;
    private final int quantity;
    private final double price; // price of one item

    public Order(String item, int quantity, double price) {
        this.item = item;
        this.quantity = quantity;
        this.price = price;
    }

    public String getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}

// Concern 1: validation. Edit this when the order rules change.
class OrderValidator {
    public void validate(Order order) {
        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
    }
}

// Concern 2: pricing. Edit this to add a discount or tax.
class PriceCalculator {
    public double calculateTotal(Order order) {
        return order.getQuantity() * order.getPrice();
    }
}

// Concern 3: database. Edit this to switch from MySQL to MongoDB.
class OrderRepository {
    public void save(Order order) {
        System.out.println("Saving order to database...");
    }
}

// Concern 4: notification. Edit this to send an SMS instead of an email.
class OrderNotifier {
    public void sendConfirmation(Order order) {
        System.out.println("Sending order confirmation email...");
    }
}

// Only calls the classes above in the right order
class OrderServiceWithSoC {
    private final OrderValidator validator;
    private final PriceCalculator priceCalculator;
    private final OrderRepository repository;
    private final OrderNotifier notifier;

    // Uses "new" to keep this example short. In real code, pass these in (see Dependency Inversion).
    public OrderServiceWithSoC() {
        this.validator = new OrderValidator();
        this.priceCalculator = new PriceCalculator();
        this.repository = new OrderRepository();
        this.notifier = new OrderNotifier();
    }

    public void placeOrder(Order order) {
        validator.validate(order); // first, so a bad order is never saved or emailed
        double totalCost = priceCalculator.calculateTotal(order);
        System.out.println("Placing order for " + order.getQuantity() + " " + order.getItem() + "(s) at a total cost of $" + totalCost);
        repository.save(order);
        notifier.sendConfirmation(order);
    }
}

public class Main {
    public static void main(String[] args) {
        // Bad example
        OrderService orderService = new OrderService();
        orderService.placeOrder("Laptop", 2, 999.99);

        // Good example: same output, but each concern can change alone
        Order order = new Order("Laptop", 2, 999.99);
        OrderServiceWithSoC orderServiceWithSoC = new OrderServiceWithSoC();
        orderServiceWithSoC.placeOrder(order);
    }
}
