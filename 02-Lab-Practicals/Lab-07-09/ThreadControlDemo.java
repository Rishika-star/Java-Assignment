public class ThreadControlDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("Thread 1: " + i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Thread 1 interrupted.");
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 3; i++)
                System.out.println("Thread 2: " + i);
        });

        Thread t3 = new Thread(() -> {
            try {
                System.out.println("Thread 3 sleeping.");
                Thread.sleep(5000);
                System.out.println("Thread 3 completed.");
            } catch (InterruptedException e) {
                System.out.println("Thread 3 interrupted.");
            }
        });

        t1.start();
        t1.join();

        t2.start();
        t2.join();

        t3.start();
        Thread.sleep(1000);
        t3.interrupt();

        t3.join();

        System.out.println("Main thread completed.");
    }
}