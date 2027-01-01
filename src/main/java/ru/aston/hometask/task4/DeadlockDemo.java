package ru.aston.hometask.task4;

public class DeadlockDemo {
    private static final Object LOCK_1 = new Object();
    private static final Object LOCK_2 = new Object();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            synchronized (LOCK_1) {
                System.out.println("Поток 1 захватил LOCK_1, ждёт LOCK_2...");
                sleepQuietly();
                synchronized (LOCK_2) {
                    System.out.println("Поток 1 захватил LOCK_2");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (LOCK_2) {
                System.out.println("Поток 2 захватил LOCK_2, ждёт LOCK_1...");
                sleepQuietly();
                synchronized (LOCK_1) {
                    System.out.println("Поток 2 захватил LOCK_1");
                }
            }
        });

        thread1.start();
        thread2.start();
    }

    private static void sleepQuietly() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}