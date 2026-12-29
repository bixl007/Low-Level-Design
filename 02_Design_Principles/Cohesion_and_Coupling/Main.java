// Cohesion and Coupling
//
// Goal: HIGH cohesion and LOW coupling, so a change stays in one place.
//
// COHESION: how well the things inside ONE class belong together.
// Spot low cohesion:  Unrelated methods in one class, like pricing and passwords.
// Fix:                Split the class, and keep data with the logic that uses it.
//
// COUPLING: how much one class depends on the details of ANOTHER class.
// Spot high coupling: Changing or replacing one class forces you to edit another.
// Fix:                Depend on an interface, not a concrete class.
//
// Zero coupling is not the goal. Classes must talk to each other to be useful.

// ********************* COHESION *********************

// BAD EXAMPLE (low cohesion): 3 unrelated jobs in one class.
class OrderService {
    double calculateTotalCost(int quantity, double price) {
        return quantity * price;
    }

    void resetPassword(String username, String newPassword) {
        System.out.println("Resetting password for user: " + username);
    }

    void sendEmail(String recipient, String subject, String body) {
        System.out.println("Sending email to: " + recipient);
    }
}

// GOOD EXAMPLE (high cohesion): each class has one focused job.

// Order data and the calculation that uses it stay together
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

    // Lives here because it only needs this class's own data
    public double calculateTotal() {
        return quantity * price;
    }
}

// Only handles passwords
class PasswordService {
    public void resetPassword(String username, String newPassword) {
        System.out.println("Resetting password for user: " + username);
    }
}

// Only sends emails
class EmailService {
    public void sendEmail(String recipient, String subject, String body) {
        System.out.println("Sending email to: " + recipient);
    }
}

// ********************* COUPLING *********************

// BAD EXAMPLE (high coupling): the payment service only works with Stripe.
class StripePaymentProcessor {
    public void processPayment(String cardNumber, double amount) {
        System.out.println("Processing payment of $" + amount + " using Stripe for card: " + cardNumber);
    }
}

class OrderPaymentService {
    // The problem is this type: it is a concrete class, so Razorpay cannot be used here
    private final StripePaymentProcessor stripePaymentProcessor;

    // Passing it in is not enough. It is still tied to Stripe.
    public OrderPaymentService(StripePaymentProcessor stripePaymentProcessor) {
        this.stripePaymentProcessor = stripePaymentProcessor;
    }

    public void payForOrder(String cardNumber, double amount) {
        stripePaymentProcessor.processPayment(cardNumber, amount);
    }
}

// GOOD EXAMPLE (low coupling): the payment service only knows the interface.
interface PaymentProcessor {
    void processPayment(String cardNumber, double amount);
}

class StripePaymentProcessorGood implements PaymentProcessor {
    @Override
    public void processPayment(String cardNumber, double amount) {
        System.out.println("Processing payment of $" + amount + " using Stripe for card: " + cardNumber);
    }
}

// To add another provider, write a class like this one. OrderPaymentServiceGood does not change.
class RazorpayPaymentProcessor implements PaymentProcessor {
    @Override
    public void processPayment(String cardNumber, double amount) {
        System.out.println("Processing payment of $" + amount + " using Razorpay for card: " + cardNumber);
    }
}

class OrderPaymentServiceGood {
    private final PaymentProcessor paymentProcessor; // interface, so any provider fits

    public OrderPaymentServiceGood(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void payForOrder(String cardNumber, double amount) {
        paymentProcessor.processPayment(cardNumber, amount);
    }
}

public class Main {
    public static void main(String[] args) {
        // Fake card number. Real code should never print a full card number.
        String cardNumber = "1234-5678-9012-3456";

        System.out.println("--- Low cohesion: one class does everything ---");
        OrderService orderService = new OrderService();
        System.out.println("Total Cost: $" + orderService.calculateTotalCost(2, 1200.00));
        orderService.resetPassword("john_doe", "new_password");
        orderService.sendEmail("john_doe@example.com", "Password Reset", "Your password has been reset.");

        System.out.println("\n--- High cohesion: each class does its own job ---");
        Order order = new Order("Laptop", 2, 1200.00);
        System.out.println("Order Details: " + order.getQuantity() + " " + order.getItem() + "(s) at $"
                + order.getPrice() + " each. Total Cost: $" + order.calculateTotal());
        new PasswordService().resetPassword("john_doe", "new_password");
        new EmailService().sendEmail("john_doe@example.com", "Password Reset", "Your password has been reset.");

        System.out.println("\n--- High coupling: works only with Stripe ---");
        OrderPaymentService orderPaymentService = new OrderPaymentService(new StripePaymentProcessor());
        orderPaymentService.payForOrder(cardNumber, order.calculateTotal());

        System.out.println("\n--- Low coupling: same service, any provider ---");
        new OrderPaymentServiceGood(new StripePaymentProcessorGood()).payForOrder(cardNumber, order.calculateTotal());
        new OrderPaymentServiceGood(new RazorpayPaymentProcessor()).payForOrder(cardNumber, order.calculateTotal());
    }
}
