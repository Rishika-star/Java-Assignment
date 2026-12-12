import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class CallableFutureDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            int sum = 0;

            for (int i = 1; i <= 5; i++) {
                sum += i;
            }

            return sum;
        };

        Future<Integer> future = executor.submit(task);

        System.out.println("Result from Callable: " + future.get());

        executor.shutdown();

        ScheduledExecutorService scheduler =
                Executors.newSingleThreadScheduledExecutor();

        scheduler.schedule(
            () -> System.out.println("Scheduled task executed."),
            2,
            TimeUnit.SECONDS
        );

        scheduler.shutdown();
    }
}