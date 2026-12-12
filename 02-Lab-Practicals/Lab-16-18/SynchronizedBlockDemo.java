class SharedResource {
    void performTask(String taskName) {
        System.out.println(Thread.currentThread().getName() + " is waiting.");

        synchronized (this) {
            System.out.println(Thread.currentThread().getName() + " started " + taskName);

            for (int i = 1; i <= 3; i++) {
                System.out.println(taskName + ": " + i);
            }

            System.out.println(Thread.currentThread().getName() + " completed " + taskName);
        }
    }
}

public class SynchronizedBlockDemo {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Thread t1 = new Thread(() -> resource.performTask("Task A"), "Thread 1");
        Thread t2 = new Thread(() -> resource.performTask("Task B"), "Thread 2");
        Thread t3 = new Thread(() -> resource.performTask("Task C"), "Thread 3");

        t1.start();
        t2.start();
        t3.start();
    }
}