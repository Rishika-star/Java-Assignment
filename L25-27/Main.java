
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

        // Create ExecutorService
        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {

            // Task 1: Factorial
            Callable<Integer> factorialTask = () -> {
                int n = 5;
                int fact = 1;

                for (int i = 1; i <= n; i++) {
                    fact = fact * i;
                }

                System.out.println("Factorial task executed by: "
                        + Thread.currentThread().getName());

                return fact;
            };

            // Task 2: Square
            Callable<Integer> squareTask = () -> {
                int n = 6;

                System.out.println("Square task executed by: "
                        + Thread.currentThread().getName());

                return n * n;
            };

            // Task 3: Sum
            Callable<Integer> sumTask = () -> {
                int sum = 0;

                for (int i = 1; i <= 10; i++) {
                    sum = sum + i;
                }

                System.out.println("Sum task executed by: "
                        + Thread.currentThread().getName());

                return sum;
            };

            // Submit tasks and store Future objects
            Future<Integer> f1 = executor.submit(factorialTask);
            Future<Integer> f2 = executor.submit(squareTask);
            Future<Integer> f3 = executor.submit(sumTask);

            // Get results
            System.out.println("\nFactorial Result: " + f1.get());
            System.out.println("Square Result: " + f2.get());
            System.out.println("Sum Result: " + f3.get());

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        } catch (ExecutionException e) {

            System.out.println("Task error: " + e.getMessage());

        } finally {

            executor.shutdown();
        }

        // ScheduledExecutorService
        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(1);

        System.out.println("\nScheduled task will execute after 3 seconds.");

        scheduler.schedule(() -> {
            System.out.println("Scheduled task executed after 3 seconds!");
            scheduler.shutdown();
        }, 3, TimeUnit.SECONDS);
    }
}
