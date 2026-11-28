import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Set<Integer> distinctHashes = ConcurrentHashMap.newKeySet();
        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                AuditLogger logger = AuditLogger.getInstance();
                int hash = System.identityHashCode(logger);
                distinctHashes.add(hash);
                System.out.println(Thread.currentThread().getName() + " -> hash: " + hash);
            }, "Thread-" + (i + 1));
        }

        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();

        System.out.println("\nDistinct instances created: " + distinctHashes.size());
        System.out.println(distinctHashes.size() > 1
                ? "RACE CONDITION: multiple Singleton instances were created!"
                : "All threads got the same instance (race did not occur this run - run again).");
    }
}
