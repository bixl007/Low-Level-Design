// O in SOLID: OCP - Open/Closed Principle
//
// What:    Open for extension, closed for modification.
//          (Add new features with new code, without editing old code.)
// Why:     Old code that already works stays safe.
// Spot it: An if-else chain that grows with every new type.
// Fix:     Create an interface, and add one new class per type.

// GOOD EXAMPLE: for a new country, just add a new TaxCalculator class.
// InvoiceService does not change.
interface TaxCalculator {
    double amountAfterTax(double amount);
}

class IndianTaxCalculator implements TaxCalculator {
    @Override
    public double amountAfterTax(double amount) {
        return amount * 1.18;
    }
}

class USATaxCalculator implements TaxCalculator {
    @Override
    public double amountAfterTax(double amount) {
        return amount * 1.07;
    }
}

class InvoiceService {
    private TaxCalculator taxCalculator;

    public InvoiceService(TaxCalculator taxCalculator) {
        this.taxCalculator = taxCalculator;
    }

    public void calculateInvoice(double amount) {
        double totalAmount = taxCalculator.amountAfterTax(amount);
        System.out.println("Total amount after tax: " + totalAmount);
    }
}

// BAD EXAMPLE: for a new country, we must edit this class and add another else-if.
class InvoiceServiceBad {
    public double calculateInvoice(double amount, String country) {
        if (country.equals("USA")) {
            return amount * 1.07;
        } 
        else if (country.equals("INDIA")) {
            return amount * 1.18;
        }
        else {
            return amount;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        // Good example
        TaxCalculator usTaxCalculator = new USATaxCalculator();
        InvoiceService invoiceService1 = new InvoiceService(usTaxCalculator);
        invoiceService1.calculateInvoice(1000.0);

        TaxCalculator indianTaxCalculator = new IndianTaxCalculator();
        InvoiceService invoiceService2 = new InvoiceService(indianTaxCalculator);
        invoiceService2.calculateInvoice(1000.0);

        // Bad example
        InvoiceServiceBad invoiceServiceBad = new InvoiceServiceBad();
        System.out.println("USA Tax: $" + invoiceServiceBad.calculateInvoice(1000, "USA"));
        System.out.println("INDIA Tax: $" + invoiceServiceBad.calculateInvoice(1000, "INDIA"));
    }
}
