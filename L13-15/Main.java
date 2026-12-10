
class BankAccount {

    int balance = 1000;

    // Without synchronization
    void withdrawWithoutSync(int amount) {

        System.out.println(
            Thread.currentThread().getName() + " is withdrawing..."
        );

        if (balance >= amount) {

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            balance = balance - amount;

            System.out.println(
                Thread.currentThread().getName() +
                " withdrawal successful. Balance: " + balance
            );

        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // With synchronization
    synchronized void withdrawWithSync(int amount) {

        System.out.println(
            Thread.currentThread().getName() + " is withdrawing..."
        );

        if (balance >= amount) {

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }

            balance = balance - amount;

            System.out.println(
                Thread.currentThread().getName() +
                " withdrawal successful. Balance: " + balance
            );

        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

class WithdrawTask extends Thread {

    BankAccount account;
    boolean useSync;

    WithdrawTask(BankAccount account, boolean useSync, String name) {
        super(name);
        this.account = account;
        this.useSync = useSync;
    }

    public void run() {

        if (useSync) {
            account.withdrawWithSync(700);
        } else {
            account.withdrawWithoutSync(700);
        }
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // WITHOUT SYNCHRONIZATION
        System.out.println("=== WITHOUT SYNCHRONIZATION ===");

        BankAccount account1 = new BankAccount();

        WithdrawTask t1 = new WithdrawTask(account1, false, "Thread-1");
        WithdrawTask t2 = new WithdrawTask(account1, false, "Thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance: " + account1.balance);


        // WITH SYNCHRONIZATION
        System.out.println("\n=== WITH SYNCHRONIZATION ===");

        BankAccount account2 = new BankAccount();

        WithdrawTask t3 = new WithdrawTask(account2, true, "Thread-3");
        WithdrawTask t4 = new WithdrawTask(account2, true, "Thread-4");

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("Final Balance: " + account2.balance);
    }
}
