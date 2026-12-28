package ru.aston.hometask.task3;

public interface DatabaseAccess {
    void query(String sql);
}

class RealDatabase implements DatabaseAccess {
    @Override
    public void query(String sql) {
        System.out.println("Выполнение запроса в БД: " + sql);
    }
}

class DatabaseProxy implements DatabaseAccess {
    private RealDatabase realDatabase;
    private final boolean hasAccess;

    public DatabaseProxy(boolean hasAccess) {
        this.hasAccess = hasAccess;
    }

    @Override
    public void query(String sql) {
        if (!hasAccess) {
            System.out.println("Доступ запрещен: нет прав на запрос.");
            return;
        }
        if (realDatabase == null) {
            realDatabase = new RealDatabase();
        }
        realDatabase.query(sql);
    }
}