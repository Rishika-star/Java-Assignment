public class ThreadLifecycleDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            try {
                System.out.println("Thread is running.");
                Thread.sleep(2000);
                System.out.println("Thread finished.");
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
            }
        });

        System.out.println("State before start: " + t1.getState());

        t1.start();

        Thread.sleep(500);
        System.out.println("State during sleep: " + t1.getState());

        t1.join();
        System.out.println("State after completion: " + t1.getState());

        Thread daemon = new Thread(() -> {
            while (true) {
                System.out.println("Daemon thread running.");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        daemon.setDaemon(true);
        daemon.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Is daemon: " + daemon.isDaemon());
        System.out.println("Priority: " + daemon.getPriority());

        daemon.start();
        Thread.sleep(1000);

        System.out.println("Main thread completed.");
    }
}