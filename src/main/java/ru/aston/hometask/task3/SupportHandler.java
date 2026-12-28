package ru.aston.hometask.task3;

public abstract class SupportHandler {
    protected SupportHandler next;

    public void setNext(SupportHandler next) {
        this.next = next;
    }

    public abstract void handle(int level);
}

class BotSupport extends SupportHandler {
    @Override
    public void handle(int level) {
        if (level == 1) {
            System.out.println("Бот закрыл базовый вопрос.");
        } else if (next != null) {
            next.handle(level);
        }
    }
}

class EngineerSupport extends SupportHandler {
    @Override
    public void handle(int level) {
        if (level >= 2) {
            System.out.println("Инженер решил сложную задачу.");
        }
    }
}