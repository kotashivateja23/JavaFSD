class PaymentMethod {
    void pay() {
        System.out.println("Processing payment");
    }
}

class CardPayment extends PaymentMethod {
    void pay() {
        System.out.println("Payment made using Credit Card");
    }
}

class MobilePayment extends PaymentMethod {
    void pay() {
        System.out.println("Payment made using UPI");
    }
}

class CashPaymentMethod extends PaymentMethod {
    void pay() {
        System.out.println("Payment made using Cash");
    }
}

class PaymentDemo {
    public static void main(String[] args) {

        PaymentMethod p;

        p = new CardPayment();
        p.pay();

        p = new MobilePayment();
        p.pay();

        p = new CashPaymentMethod();
        p.pay();
    }
}