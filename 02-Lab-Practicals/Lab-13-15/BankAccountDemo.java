class Counter {
    int count = 0;

    void increment() {
        count++;
    }

    synchronized void synchronizedIncrement() {
        count++;
    }
}

public class BankAccountDemo {
    public static void main(String[] args) throws InterruptedException {
        Counter c1 = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                c1.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                c1.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Without synchronization: " + c1.count);

        Counter c2 = new Counter();

        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                c2.synchronizedIncrement();
            }
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                c2.synchronizedIncrement();
            }
        });

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("With synchronization: " + c2.count);
    }
}