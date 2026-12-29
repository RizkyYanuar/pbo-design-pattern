package StructuralPattern.AdapterPattern;

interface Payment {
    void pay(double amount);
}

class ThirdPartyPayment {
    public void processPayment(
        double nominal, String currency
    ) {
        System.out.println(
            "Pembayaran berhasil: "
            + currency + " " + nominal
        );
    }
}

class PaymentAdapter implements Payment {
    private ThirdPartyPayment service;

    public PaymentAdapter(ThirdPartyPayment service) {
        this.service = service;
    }

    @Override
    public void pay(double amount) {
        service.processPayment(amount, "IDR");
    }
}

public class Main {
    public static void main(String[] args) {
        ThirdPartyPayment service =
            new ThirdPartyPayment();

        Payment payment =
            new PaymentAdapter(service);

        payment.pay(125000);
    }
}