public class StudentPortal {
    private final DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();

    public DatabaseConnectionManager getDb() { return db; }

    public void run() {
        db.executeQuery("StudentPortal", "SELECT * FROM students WHERE id = 1000");
    }
}
