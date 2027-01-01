// L in SOLID: LSP - Liskov Substitution Principle
//
// What:    A child class should work anywhere its parent class works.
// Why:     Code written for the parent never gets a surprise from a child.
// Spot it: A child overrides a method only to throw an error or do nothing.
// Fix:     Extend a class only if the child can do everything the parent promises.

// BAD EXAMPLE: the parent promises two things, but the child can do only one.
class NotificationBad {
    public void sendNotification() {
        System.out.println("Email Sent");
    }

    // Fine for email, but not every notification can carry a file
    public void attachFile() {
        System.out.println("File attached");
    }
}

class TextNotificationBad extends NotificationBad {
    @Override
    public void sendNotification() {
        System.out.println("Text Notification sent");
    }

    // Breaks the parent's promise: code that works with the parent crashes here
    @Override
    public void attachFile() {
        throw new UnsupportedOperationException("Text message cannot have a file");
    }
}

// GOOD EXAMPLE: the parent promises only what every child can do, which is send.
abstract class Notification {
    public abstract void sendNotification();
}

// Child 1: sends an email. Only email can carry a file, so attachFile() lives here.
class EmailNotification extends Notification {
    @Override
    public void sendNotification() {
        System.out.println("Email Sent");
    }

    public void attachFile() {
        System.out.println("File attached");
    }
}

// Child 2: sends a text message
class TextNotification extends Notification {
    @Override
    public void sendNotification() {
        System.out.println("Text Notification sent");
    }
}

// Child 3: sends a WhatsApp message
class WpNotification extends Notification {
    @Override
    public void sendNotification() {
        System.out.println("Whatsapp notification sent");
    }
}

public class Main {
    // Knows only the parent, yet works with every child. This is LSP.
    static void alertUser(Notification notification) {
        notification.sendNotification();
    }

    public static void main(String[] args) {
        // Bad example: the same call works for the parent but fails for the child
        NotificationBad emailBad = new NotificationBad();
        emailBad.attachFile();

        NotificationBad textBad = new TextNotificationBad();
        try {
            textBad.attachFile();
        } catch (UnsupportedOperationException e) {
            System.out.println("LSP broken: " + e.getMessage());
        }

        // Good example: swap in any child and alertUser() still works
        alertUser(new EmailNotification());
        alertUser(new TextNotification());
        alertUser(new WpNotification());

        // Need a file? Ask for an EmailNotification, which can always attach one.
        EmailNotification email = new EmailNotification();
        email.attachFile();

        // new TextNotification().attachFile(); // does not compile, so it can never crash at runtime
    }
}
