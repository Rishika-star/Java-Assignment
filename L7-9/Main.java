
class TaskOne extends Thread {

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread 1: Task " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread 1 interrupted!");
            }
        }

        System.out.println("Thread 1 completed.");
    }
}

class TaskTwo extends Thread {

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread 2: Task " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread 2 interrupted!");
            }
        }

        System.out.println("Thread 2 completed.");
    }
}

class TaskThree extends Thread {

    public void run() {
        try {
            System.out.println("Thread 3 is going to sleep...");

            Thread.sleep(5000);

            System.out.println("Thread 3 completed sleeping.");

        } catch (InterruptedException e) {
            System.out.println("Thread 3 was interrupted!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        TaskOne t1 = new TaskOne();
        TaskTwo t2 = new TaskTwo();
        TaskThree t3 = new TaskThree();

        t1.setName("First-Thread");
        t2.setName("Second-Thread");
        t3.setName("Third-Thread");

        // Start all three threads
        t1.start();
        t2.start();
        t3.start();

        // Interrupt sleeping thread after 1 second
        try {
            Thread.sleep(1000);
            t3.interrupt();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted!");
        }

        // Wait for Thread 1 to complete
        try {
            t1.join();
            System.out.println("Thread 1 joined successfully.");

            // Wait for Thread 2 to complete
            t2.join();
            System.out.println("Thread 2 joined successfully.");

            // Wait for Thread 3 to complete
            t3.join();
            System.out.println("Thread 3 joined successfully.");

        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted while waiting.");
        }

        System.out.println("All threads completed!");
    }
}
