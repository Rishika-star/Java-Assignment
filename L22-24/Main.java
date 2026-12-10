
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class MyTask implements Runnable {

    private int taskId;

    MyTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {

        System.out.println(
            "Task " + taskId +
            " is executing by " +
            Thread.currentThread().getName()
        );

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Task interrupted");
        }

        System.out.println("Task " + taskId + " completed");
    }
}

public class Main {

    public static void main(String[] args) {

        // Create a fixed thread pool of 3 threads
        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        // Submit 5 tasks
        for (int i = 1; i <= 5; i++) {

            MyTask task = new MyTask(i);

            executor.submit(task);
        }

        // Stop accepting new tasks
        executor.shutdown();

        try {

            // Wait for all tasks to complete
            if (executor.awaitTermination(1, TimeUnit.MINUTES)) {

                System.out.println("All tasks completed.");

            } else {

                System.out.println("Some tasks did not finish in time.");
                executor.shutdownNow();
            }

        } catch (InterruptedException e) {

            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("ExecutorService terminated.");
    }
}
