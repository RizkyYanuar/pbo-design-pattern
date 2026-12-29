package BehavioralPattern.StrategyPattern;

interface PaymentStrategy {
    void pay(double amount);
}

class BankTransfer implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println(
            "Pembayaran transfer bank: Rp" + amount
        );
    }
}

class EWallet implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println(
            "Pembayaran e-wallet: Rp" + amount
        );
    }
}

class CreditCard implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println(
            "Pembayaran kartu kredit: Rp" + amount
        );
    }
}

class PaymentContext {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        strategy.pay(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        context.setStrategy(new BankTransfer());
        context.executePayment(150000);

        context.setStrategy(new EWallet());
        context.executePayment(75000);

        context.setStrategy(new CreditCard());
        context.executePayment(250000);
    }
}