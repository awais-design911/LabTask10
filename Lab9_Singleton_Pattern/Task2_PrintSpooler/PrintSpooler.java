import java.util.LinkedList;
import java.util.Queue;

/** Singleton holding ONE shared FIFO queue of print jobs for all labs. */
public class PrintSpooler {
    private static PrintSpooler instance;
    private final Queue<String> pendingJobs = new LinkedList<>();

    private PrintSpooler() { }

    public static synchronized PrintSpooler getInstance() {
        if (instance == null) {
            instance = new PrintSpooler();
        }
        return instance;
    }

    public synchronized void addPrintJob(String labName, String documentName) {
        pendingJobs.add(labName + " -> " + documentName);
        System.out.println("[Spooler] Job added by " + labName + ": " + documentName
                + " (pending: " + pendingJobs.size() + ")");
    }

    public synchronized void processNextJob() {
        String job = pendingJobs.poll();            // removes the head (FIFO)
        if (job == null) {
            System.out.println("[Spooler] No pending jobs.");
            return;
        }
        System.out.println("[Spooler] Printing: " + job + " (remaining: " + pendingJobs.size() + ")");
    }

    public synchronized int getPendingJobCount() {
        return pendingJobs.size();
    }
}
