public class Task02 {

    public static void run() {
        BankAccount account = new BankAccount(1000);

        Runnable withdrawTask = () -> {
            account.withdraw(300);
        };

        for (int i = 0; i < 5; i++) {
            new Thread(withdrawTask, "ATM-" + i).start();
        }
    }

}
