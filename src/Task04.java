import java.util.concurrent.*;

public class Task04 {

    public static void run() {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (int i = 1; i <= 10; i++) {
            final int transactionId = i;
            String status = i%2 == 0 ? "SUCCESS" : "FAILURE";
            Callable<String> task = () -> {
                String threadName = Thread.currentThread().getName();
                System.out.println("Processing transaction: " + transactionId + " by " + threadName);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                return "Transaction " + transactionId + " processed by " + threadName + ": " + status;
            };

            Future<String> futureResult = executor.submit(task);

            String result = null;
            try {
                result = futureResult.get();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
            System.out.println(result);

        }

        executor.shutdown();
    }
}
