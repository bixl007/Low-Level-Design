// KISS - Keep It Simple, Stupid
//
// What:    Choose the simplest solution that works.
// Why:     Simple code is easier to read, test and fix.
// Spot it: Many classes or interfaces for a very small job.
// Fix:     Remove the extra layers and write it directly.

// BAD EXAMPLE: 1 interface + 5 classes, just to add, subtract, multiply and divide.
interface Operation {
    double calculate(double a, double b);
}

class Addition implements Operation {
    @Override
    public double calculate(double a, double b) {
        return a + b;
    }
}

class Subtraction implements Operation {
    @Override
    public double calculate(double a, double b) {
        return a - b;
    }
}

class Multiplication implements Operation {
    @Override
    public double calculate(double a, double b) {
        return a * b;
    }
}

class Division implements Operation {
    @Override
    public double calculate(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a / b;
    }
}

class Calculator {
    public double performOperation(Operation operation, double a, double b) {
        return operation.calculate(a, b);
    }
}

// GOOD EXAMPLE: 1 class with 4 small methods does the same job.
class SimpleCalculator {
    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed.");
        }
        return a / b;
    }
}

public class Main {
    public static void main(String[] args) {
        // Bad example
        Calculator calculator = new Calculator();
        double a = 10;
        double b = 5;

        System.out.println(calculator.performOperation(new Addition(), a, b));
        System.out.println(calculator.performOperation(new Subtraction(), a, b));
        System.out.println(calculator.performOperation(new Multiplication(), a, b));
        System.out.println(calculator.performOperation(new Division(), a, b));

        // Good example
        SimpleCalculator simpleCalculator = new SimpleCalculator();
        System.out.println(simpleCalculator.add(a, b));
        System.out.println(simpleCalculator.subtract(a, b));
        System.out.println(simpleCalculator.multiply(a, b));
        System.out.println(simpleCalculator.divide(a, b));

    }

}
