package ru.aston.hometask.task3;

public class Task3Runner {
    public static void main(String[] args) {
        // 1. Стратегия
        OrderPayment payment = new OrderPayment();
        payment.setStrategy(new CardPayment());
        payment.process(1500);
        payment.setStrategy(new CashPayment());
        payment.process(500);

        // 2. Цепочка обязанностей
        SupportHandler bot = new BotSupport();
        SupportHandler engineer = new EngineerSupport();
        bot.setNext(engineer);
        bot.handle(1);
        bot.handle(2);

        // 3. Билдер
        Computer pc = new Computer.Builder()
                .setCpu("Intel Core i7")
                .setRam(16)
                .setHasGpu(true)
                .build();
        System.out.println(pc);

        // 4. Прокси
        DatabaseAccess guestDb = new DatabaseProxy(false);
        guestDb.query("SELECT * FROM users");
        DatabaseAccess adminDb = new DatabaseProxy(true);
        adminDb.query("SELECT * FROM users");

        // 5. Декоратор
        Notifier notifier = new SmsDecorator(new EmailNotifier());
        notifier.send("Заказ оформлен");

        // 6. Адаптер
        UsbPort adapter = new TypeCToUsbAdapter(new TypeCDevice());
        adapter.connectUsb();
    }
}