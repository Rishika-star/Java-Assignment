class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++)
            System.out.println("Thread class: " + i);
    }
}

public class ThreadCreationDemo {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();

        Runnable task = () -> {
            for (int i = 1; i <= 5; i++)
                System.out.println("Runnable interface: " + i);
        };

        Thread t2 = new Thread(task);

        t1.start();
        t2.start();
    }
}