/**
 * Lazy Singleton: the single shared database connection manager.
 * (Single-threaded lazy version, as required by Task 1.)
 */
public class DatabaseConnectionManager {
    private static DatabaseConnectionManager instance;
    private static int constructorCount = 0;     // how many times the constructor ran

    private DatabaseConnectionManager() {
        constructorCount++;
        System.out.println("[DB] Opening a NEW database connection (constructor call #" + constructorCount + ")");
    }

    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }

    public static int getConstructorCount() {
        return constructorCount;
    }

    public void executeQuery(String moduleName, String sql) {
        System.out.println("[DB] " + moduleName + " executed: " + sql);
    }
}
