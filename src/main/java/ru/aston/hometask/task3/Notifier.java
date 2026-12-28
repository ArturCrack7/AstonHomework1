package ru.aston.hometask.task3;

public interface Notifier {
    void send(String message);
}

class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsDecorator implements Notifier {
    private final Notifier wrapped;

    public SmsDecorator(Notifier wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void send(String message) {
        wrapped.send(message);
        System.out.println("SMS: " + message);
    }
}