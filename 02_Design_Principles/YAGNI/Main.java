// YAGNI - You Aren't Gonna Need It
//
// What:    Build only what is needed today.
// Why:     Extra code takes time to write and maintain, and may never be used.
// Spot it: "We might need this later."
// Fix:     Leave it out. Add it when someone really needs it.
//
// Task for this example: store a user's name.

// BAD EXAMPLE: also stores email, phone and address, which nobody asked for.
class User {
    private String name;
    private String email;
    private String phoneNumber;
    private String address;

    public User(String name, String email, String phoneNumber, String address) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

// GOOD EXAMPLE: stores only the name.
class SimpleUser {
    private String name;

    public SimpleUser(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class Main {
    public static void main(String[] args) {
        // Bad example
        User user = new User("John Doe", "john.doe@example.com", "123-456-7890", "123 Main St");
        System.out.println("User Name: " + user.getName());

        // Good example
        SimpleUser simpleUser = new SimpleUser("John Doe");
        System.out.println("Simple User Name: " + simpleUser.getName());
    }
}
