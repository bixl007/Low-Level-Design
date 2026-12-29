// LoD - Law of Demeter
//
// What:    Talk only to your close friends, not to strangers.
// Why:     If a class deep inside changes, your code does not break.
// Spot it: Long chains like a.getB().getC().getName()
// Fix:     Ask the object directly for what you need.
//
// A method can call methods of:
// 1. Its own object (this)
// 2. Its parameters
// 3. Objects it creates
// 4. Its object's fields

// BAD EXAMPLE: OrderService must know about Customer, Address and City.
class City {
    private String name;
    City(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Address {
    private City city;

    Address(City city) {
        this.city = city;
    }

    public City getCity() {
        return city;
    }
}

class Customer {
    private Address address;

    Customer(Address address) {
        this.address = address;
    }

    public Address getAddress() {
        return address;
    }
}

class OrderService {
    public void placeOrder(Customer customer) {
        // Long chain: Customer -> Address -> City -> name
        String cityName = customer.getAddress().getCity().getName();
        System.out.println("Placing order for customer in city: " + cityName);
    }
}

// GOOD EXAMPLE: NewOrderService only needs to know about NewCustomer.
class NewCustomer {
    private String cityName;

    NewCustomer(String cityName) {
        this.cityName = cityName;
    }

    public String getCityName() {
        return cityName;
    }
}

class NewOrderService {
    public void placeOrder(NewCustomer customer) {
        // One direct call to its own parameter
        String cityName = customer.getCityName();
        System.out.println("Placing order for customer in city: " + cityName);
    }
}

public class Main {
    public static void main(String[] args) {
        // Bad example
        City city = new City("New York");
        Address address = new Address(city);
        Customer customer = new Customer(address);
        OrderService orderService = new OrderService();
        orderService.placeOrder(customer);

        // Good example
        NewCustomer newCustomer = new NewCustomer("New York");
        NewOrderService newOrderService = new NewOrderService();
        newOrderService.placeOrder(newCustomer);
    }
}
