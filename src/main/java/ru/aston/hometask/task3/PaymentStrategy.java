package ru.aston.hometask.task3;

public interface PaymentStrategy {
    void pay(int amount);
}

class CardPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Оплата картой: " + amount + " руб.");
    }
}

class CashPayment implements PaymentStrategy {
    @Override
    public void pay(int amount) {
        System.out.println("Оплата наличными: " + amount + " руб.");
    }
}

class OrderPayment {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void process(int amount) {
        if (strategy != null) {
            strategy.pay(amount);
        }
    }
}