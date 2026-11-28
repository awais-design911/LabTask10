public class FeeBillingService {
    private final DatabaseConnectionManager db = DatabaseConnectionManager.getInstance();

    public DatabaseConnectionManager getDb() { return db; }

    public void run() {
        db.executeQuery("FeeBillingService", "SELECT SUM(amount) FROM fee_vouchers WHERE status = 'UNPAID'");
    }
}
