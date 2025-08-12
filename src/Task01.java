public class Task01 {

    public static void run() {
        String[] accounts = {"ACC1001", "ACC1002", "ACC1003", "ACC1004", "ACC1005"};

        for (String account : accounts) {
            Runnable transactionTask = () -> {
                try {
                    System.out.println("Processing transaction for account: " + account);
                    // Sleep for 1 second to simulate transaction processing.
                    Thread.sleep(1000);
                    System.out.println("Transaction for account: " + account + " completed.");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            };
            // Create Thread with Runnable
            Thread transactionThread = new Thread(transactionTask);
            // Start thread
            transactionThread.start();
        }
    }
}
