interface Payable {
    void processPayment(double amount);
    String getPaymentDetails();
    void refundPayment(double amount);
}

interface Taxable {
    double calculateTax();
    void generateTaxInvoice();
}

interface loggable {
    void logActivity(String action);    
}

class CreditCardPayment implements Payable, Taxable, loggable {
    private String cardNumber;
    private String status = "Pending";
    private double amount;
    private double tax;
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment(double amount){
        this.amount  = amount;
        System.out.println("Processing credit card payment of $" + amount + " for card number: " + cardNumber);
        this.status = "Completed";
        logActivity("Payment processed: $" + amount);
    }

    @Override
    public String getPaymentDetails() {
        return "Credit Card Payment - Card Number: " + cardNumber + ", Amount: $" + amount + ", Status: " + status;
    }

    @Override
    public void refundPayment(double amount) {
        System.out.println("Refunding credit card payment of $" + amount + " for card number: " + cardNumber);
        this.status = "Refunded";
        logActivity("Payment refunded: $" + amount);
    }

    @Override
    public double calculateTax() {
        tax = amount * 0.18; // Assuming 18% tax
        return tax;
    }
    @Override
    public void generateTaxInvoice() {
        System.out.println("Generating tax invoice for credit card payment of $" + amount + " with tax: $" + tax);
    }

    @Override
    public void logActivity(String action) {
        System.out.println("Activity Log: " + action);
    }
}

public class class_work {
    public static void main(String[] args) {
        CreditCardPayment payment = new CreditCardPayment("1234-5678-9012-3456");
        payment.processPayment(250.00);
        System.out.println(payment.getPaymentDetails());
        System.out.println("Tax: $" + payment.calculateTax());
        payment.generateTaxInvoice();
        payment.refundPayment(250.00);
        System.out.println(payment.getPaymentDetails());
    }
}