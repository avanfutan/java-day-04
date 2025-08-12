import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Task03 {

    public static void run() {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 10; i++) {
            final int transactionId = i;
            Runnable transactionTask = () -> {
                String threadName = Thread.currentThread().getName();
                System.out.println("Processing transaction " + transactionId + " by " + threadName);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Transaction " + transactionId + " completed by " + threadName);
            };

            executor.execute(transactionTask);
        }

        executor.shutdown();
    }
}
