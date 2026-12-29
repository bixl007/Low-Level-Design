// L in SOLID: LSP - Liskov Substitution Principle
//
// What:    A child class should work anywhere its parent class works.
// Why:     Code written for the parent never gets a surprise from a child.
// Spot it: A child overrides a method only to throw an error or do nothing.
// Fix:     Extend a class only if the child can do everything the parent promises.

// GOOD EXAMPLE: the parent promises to send a notification, and both children do.
class Notification {
    // The parent sends an email
    public void sendNotification() {
        System.out.println("Email Sent");
    }
}

// Child 1: sends a text message
class TextNotification extends Notification {
    @Override
    public void sendNotification() {
        System.out.println("Text Notification sent");
    }
}

// Child 2: sends a WhatsApp message
class WpNotification extends Notification {
    @Override
    public void sendNotification() {
        System.out.println("Whatsapp notification sent");
    }
}

public class Main {
    public static void main(String[] args) {
        // Parent object
        Notification notification = new Notification();
        notification.sendNotification();

        // Child objects in a parent variable: everything still works
        Notification textNotification = new TextNotification();
        textNotification.sendNotification();

        Notification wpNotification = new WpNotification();
        wpNotification.sendNotification();
    }
}
