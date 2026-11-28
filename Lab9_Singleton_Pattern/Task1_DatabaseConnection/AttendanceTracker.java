public class AttendanceTracker {
    private final DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();

    public DatabaseConnectionManager getDb() { return db; }

    public void run() {
        db.executeQuery("AttendanceTracker", "UPDATE attendance SET present = 1 WHERE student_id = 1000");
    }
}
