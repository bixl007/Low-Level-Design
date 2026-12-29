// DRY - Don't Repeat Yourself
//
// What:    Write each piece of logic in only one place.
// Why:     When it changes, you fix it once instead of everywhere.
// Spot it: The same code is copy-pasted into many classes.
// Fix:     Move it into one shared class and reuse it.

// BAD EXAMPLE: isValidEmail() is copied into all 3 services.
class AuthService {
    public boolean isValidEmail(String email) {
        if(email == null || email.isEmpty()) {
            return false;
        }
        if(!email.contains("@") || !email.contains(".")) {
            return false;
        }

        return true;
    }

    public void authenticate(String email) {
        if(isValidEmail(email)) {
            System.out.println("Successfully authenticated user: " + email);
        } else {
            System.out.println("Invalid email provided.");
        }
    }
}

class PaymentService {
    public boolean isValidEmail(String email) {
        if(email == null || email.isEmpty()) {
            return false;
        }
        if(!email.contains("@") || !email.contains(".")) {
            return false;
        }

        return true;
    }

    public void processPayment(String email) {
        if(isValidEmail(email)) {
            System.out.println("Processing payment for user: " + email);
        } else {
            System.out.println("Invalid email provided.");
        }
    }
}

class MessageService {
    public boolean isValidEmail(String email) {
        if(email == null || email.isEmpty()) {
            return false;
        }
        if(!email.contains("@") || !email.contains(".")) {
            return false;
        }

        return true;
    }

    public void sendMessage(String email) {
        if(isValidEmail(email)) {
            System.out.println("Sending message to user: " + email);
        } else {
            System.out.println("Invalid email provided.");
        }
    }
}

// GOOD EXAMPLE: isValidEmail() is written once, and all 3 services reuse it.
class EmailValidator {
    public static boolean isValidEmail(String email) {
        if(email == null || email.isEmpty()) {
            return false;
        }
        if(!email.contains("@") || !email.contains(".")) {
            return false;
        }

        return true;
    }
}

class AuthServiceGood {
    public void authenticate(String email) {
        if(EmailValidator.isValidEmail(email)) {
            System.out.println("Successfully authenticated user: " + email);
        } else {
            System.out.println("Invalid email provided.");
        }
    }
}

class PaymentServiceGood {
    public void processPayment(String email) {
        if(EmailValidator.isValidEmail(email)) {
            System.out.println("Processing payment for user: " + email);
        } else {
            System.out.println("Invalid email provided.");
        }
    }
}

class MessageServiceGood {
    public void sendMessage(String email) {
        if(EmailValidator.isValidEmail(email)) {
            System.out.println("Sending message to user: " + email);
        } else {
            System.out.println("Invalid email provided.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Bad example
        AuthService authService = new AuthService();
        authService.authenticate("user@example.com");
        PaymentService paymentService = new PaymentService();
        paymentService.processPayment("user@example.com");
        MessageService messageService = new MessageService();
        messageService.sendMessage("user@example.com");

        // Good example
        AuthServiceGood authServiceGood = new AuthServiceGood();
        authServiceGood.authenticate("user@example.com");
        PaymentServiceGood paymentServiceGood = new PaymentServiceGood();
        paymentServiceGood.processPayment("user@example.com");
        MessageServiceGood messageServiceGood = new MessageServiceGood();
        messageServiceGood.sendMessage("user@example.com");
        
    }
}
