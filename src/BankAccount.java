public class BankAccount {
    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    public synchronized void withdraw(int amount) {
        // TODO: Print which thread is trying to withdraw
        String currentThreadName = Thread.currentThread().getName();
        System.out.println(currentThreadName + " attempting to withdraw " + amount);
        // TODO: Check and update balance
        if (balance > amount) {
            balance -= amount;
            System.out.println(currentThreadName + " successfully withdrew $" + amount + ". Remaining balance: $" + balance);
        } else {
            System.out.println(currentThreadName + " failed to withdraw. Insufficient funds. Remaining balance: $" + balance);
        }

    }

}
