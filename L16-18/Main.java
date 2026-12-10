
class SharedTasks {

    private final Object lockOne = new Object();
    private final Object lockTwo = new Object();

    // Operation 1 using synchronized block
    public void taskOne() {
        System.out.println("Task One started");

        synchronized (lockOne) {
            System.out.println("Task One: Critical section started");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Task One: Critical section completed");
        }
    }

    // Operation 2 using synchronized block
    public void taskTwo() {
        System.out.println("Task Two started");

        synchronized (lockTwo) {
            System.out.println("Task Two: Critical section started");

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Task Two: Critical section completed");
        }
    }

    // Operation 1 using synchronized method
    public synchronized void synchronizedTaskOne() {
        System.out.println("Synchronized Method: Task One started");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Synchronized Method: Task One completed");
    }

    // Operation 2 using synchronized method
    public synchronized void synchronizedTaskTwo() {
        System.out.println("Synchronized Method: Task Two started");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Synchronized Method: Task Two completed");
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {

        SharedTasks obj = new SharedTasks();

        System.out.println("===== SYNCHRONIZED BLOCK =====");

        Thread t1 = new Thread(() -> obj.taskOne());
        Thread t2 = new Thread(() -> obj.taskTwo());

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\n===== SYNCHRONIZED METHOD =====");

        Thread t3 = new Thread(() -> obj.synchronizedTaskOne());
        Thread t4 = new Thread(() -> obj.synchronizedTaskTwo());

        t3.start();
        t4.start();

        t3.join();
        t4.join();
    }
}
