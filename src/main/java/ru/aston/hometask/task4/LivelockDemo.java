package ru.aston.hometask.task4;

public class LivelockDemo {
    static class Spoon {
        private Worker owner;

        public Spoon(Worker owner) {
            this.owner = owner;
        }

        public Worker getOwner() {
            return owner;
        }

        public synchronized void setOwner(Worker owner) {
            this.owner = owner;
        }

        public synchronized void use() {
            System.out.println(owner.name + " поел!");
        }
    }

    static class Worker {
        private final String name;
        private boolean isHungry;

        public Worker(String name) {
            this.name = name;
            this.isHungry = true;
        }

        public void eatWith(Spoon spoon, Worker spouse) {
            while (isHungry) {
                if (spoon.getOwner() != this) {
                    sleepQuietly();
                    continue;
                }
                if (spouse.isHungry) {
                    System.out.println(name + ": Ешь сначала ты, " + spouse.name);
                    spoon.setOwner(spouse);
                    sleepQuietly();
                    continue;
                }
                spoon.use();
                isHungry = false;
                spoon.setOwner(spouse);
            }
        }

        private void sleepQuietly() {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        Worker worker1 = new Worker("Поток-1");
        Worker worker2 = new Worker("Поток-2");
        Spoon spoon = new Spoon(worker1);

        new Thread(() -> worker1.eatWith(spoon, worker2)).start();
        new Thread(() -> worker2.eatWith(spoon, worker1)).start();
    }
}