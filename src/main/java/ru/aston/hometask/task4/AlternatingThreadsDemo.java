package ru.aston.hometask.task4;

public class AlternatingThreadsDemo {
    private static final Object LOCK = new Object();
    private static boolean isFirstTurn = true;

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                synchronized (LOCK) {
                    while (!isFirstTurn) {
                        waitQuietly();
                    }
                    System.out.println("1");
                    isFirstTurn = false;
                    sleepQuietly();
                    LOCK.notifyAll();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                synchronized (LOCK) {
                    while (isFirstTurn) {
                        waitQuietly();
                    }
                    System.out.println("2");
                    isFirstTurn = true;
                    sleepQuietly();
                    LOCK.notifyAll();
                }
            }
        });

        thread1.start();
        thread2.start();
    }

    private static void waitQuietly() {
        try {
            LOCK.wait();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void sleepQuietly() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}