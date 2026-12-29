// I in SOLID: ISP - Interface Segregation Principle
//
// What:    Many small interfaces are better than one big interface.
// Why:     A class should not be forced to write methods it does not need.
// Spot it: A class has empty methods just to satisfy an interface.
// Fix:     Split the big interface by role.

// BAD EXAMPLE: a rider would have to write drive(), and a driver payRide().
interface Uber {
    void bookRide();
    void acceptRide();
    void drive();
    void endRide();
    void payRide();
}

// GOOD EXAMPLE: one interface for riders and one for drivers.
interface RiderInterface {
    void bookRide();
    void payRide();
}

interface DriverInterface {
    void acceptRide();
    void drive();
    void endRide();
}

class Rider implements RiderInterface {
    @Override
    public void bookRide() {
        System.out.println("Ride booked");
    }

    @Override
    public void payRide() {
        System.out.println("Ride paid");
    }
}

class Driver implements DriverInterface {
    @Override
    public void acceptRide() {
        System.out.println("Ride accepted");
    }

    @Override
    public void drive() {
        System.out.println("Driving");
    }

    @Override
    public void endRide() {
        System.out.println("Ride ended");
    }
}

class Main {
    public static void main(String[] args) {
        Rider rider = new Rider();
        rider.bookRide();
        rider.payRide();

        Driver driver = new Driver();
        driver.acceptRide();
        driver.drive();
        driver.endRide();
    }
}
