/** FIXED: thread-safe lazy Singleton using volatile + Double-Checked Locking. */
public class AuditLogger {
    // volatile prevents other threads from seeing a partially constructed object
    private static volatile AuditLogger instance;

    private AuditLogger() { }

    public static AuditLogger getInstance() {
        if (instance == null) {                         // 1st check (no lock, fast path)
            synchronized (AuditLogger.class) {
                if (instance == null) {                 // 2nd check (inside the lock)
                    try {
                        Thread.sleep(50);               // same simulated latency
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    instance = new AuditLogger();
                }
            }
        }
        return instance;
    }
}
