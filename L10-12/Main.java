
class MyThread extends Thread {

    volatile boolean continueRunning = true;
    volatile boolean allowSleep = false;

    public void run() {

        System.out.println("Thread is RUNNABLE");

        // Wait until main thread allows sleep
        while (continueRunning) {
            if (allowSleep) {
                break;
            }
        }

        try {
            System.out.println("Thread going to sleep...");
            Thread.sleep(3000);

            synchronized (this) {
                System.out.println("Thread going into WAITING state...");
                wait();
            }

        } catch (InterruptedException e) {
            System.out.println("Thread interrupted!");
        }

        System.out.println("Thread execution completed.");
    }
}

class DaemonTask extends Thread {

    public void run() {
        while (true) {
            System.out.println("Daemon thread is running...");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {

        MyThread t1 = new MyThread();

        // Set priority
        t1.setPriority(Thread.MAX_PRIORITY);

        // NEW state
        System.out.println("State before start: " + t1.getState());

        t1.start();

        // Wait until thread is running
        while (t1.getState() != Thread.State.RUNNABLE) {
            Thread.yield();
        }

        // RUNNABLE state
        System.out.println("Current state: " + t1.getState());

        // Allow thread to sleep
        t1.allowSleep = true;

        // TIMED_WAITING state
        while (t1.getState() != Thread.State.TIMED_WAITING) {
            Thread.yield();
        }

        System.out.println("Current state: " + t1.getState());

        // WAITING state
        while (t1.getState() != Thread.State.WAITING) {
            Thread.yield();
        }

        System.out.println("Current state: " + t1.getState());

        synchronized (t1) {
            t1.notify();
        }

        // Wait for thread completion
        t1.join();

        // TERMINATED state
        System.out.println("Final state: " + t1.getState());

        // Create daemon thread
        DaemonTask daemon = new DaemonTask();

        daemon.setDaemon(true);
        daemon.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Is daemon? " + daemon.isDaemon());

        daemon.start();

        System.out.println("Daemon priority: " + daemon.getPriority());

        System.out.println("Main thread completed.");
    }
}
