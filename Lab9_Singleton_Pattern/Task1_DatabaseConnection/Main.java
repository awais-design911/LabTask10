public class Main {
    public static void main(String[] args) {
        StudentPortal portal = new StudentPortal();
        FeeBillingService billing = new FeeBillingService();
        AttendanceTracker tracker = new AttendanceTracker();

        DatabaseConnectionManager db1 = portal.getDb();
        DatabaseConnectionManager db2 = billing.getDb();
        DatabaseConnectionManager db3 = tracker.getDb();

        System.out.println("\n--- Identity hash codes ---");
        System.out.println("StudentPortal      : " + System.identityHashCode(db1));
        System.out.println("FeeBillingService  : " + System.identityHashCode(db2));
        System.out.println("AttendanceTracker  : " + System.identityHashCode(db3));

        System.out.println("\n--- Sample queries ---");
        portal.run();
        billing.run();
        tracker.run();

        System.out.println("\n--- Proof of a single instance ---");
        System.out.println("db1 == db2 : " + (db1 == db2));
        System.out.println("db2 == db3 : " + (db2 == db3));
        System.out.println("db1 == db3 : " + (db1 == db3));
        System.out.println("Constructor executed " + DatabaseConnectionManager.getConstructorCount() + " time(s)");
        System.out.println(DatabaseConnectionManager.getConstructorCount() == 1
                ? "RESULT: Only ONE database connection object was instantiated."
                : "RESULT: FAILED - multiple instances created!");
    }
}
