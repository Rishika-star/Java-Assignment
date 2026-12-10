
class MyThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(
                "Thread Class: " + i +
                " | Thread Name: " + Thread.currentThread().getName()
            );
        }
    }
}

class MyRunnable implements Runnable {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(
                "Runnable Interface: " + i +
                " | Thread Name: " + Thread.currentThread().getName()
            );
        }
    }
}

public class Main1 {

    public static void main(String[] args) {

        // Thread using Thread class
        MyThread t1 = new MyThread();

        // Thread using Runnable interface
        MyRunnable task = new MyRunnable();
        Thread t2 = new Thread(task);

        // Set thread names
        t1.setName("Thread-One");
        t2.setName("Thread-Two");

        // Start both threads
        t1.start();
        t2.start();
    }
}
