/** NAIVE lazy Singleton: NOT thread-safe (check-then-act race condition). */
public class AuditLogger {
    private static AuditLogger instance;

    private AuditLogger() { }

    public static AuditLogger getInstance() {
        if (instance == null) {
            try {
                Thread.sleep(50);            // simulate initialization latency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            instance = new AuditLogger();    // several threads can reach here
        }
        return instance;
    }
}
